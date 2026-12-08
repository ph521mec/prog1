import java.time.LocalDate
import scala.util.Try
import scala.util.Success
import scala.util.Failure

@main def main(): Unit =
  // Bibliothek, Personal und Mitglieder
  val bib       = Circulation()
  val librarian = Librarian("1", "Der Bibliothekar Maier")
  val ada       = Student(CardId(1), "Ada Lovelace", MatriculationNumber(123))
  val prof      = Staff(CardId(2), "Prof. Marko Boger")

  // Bücher und ihre Exemplare
  val dbbdw           = Book(Isbn("1111-1111-11111-4"), "Das beste Buch der Welt", Shelving.Lending)
  val wmprogb         = Book(Isbn("2222-2222-22222-5"), "Wie man Prog besteht", Shelving.CourseReserve)
  val dbbdwExemplar   = Copy("01010101000011", dbbdw)
  val wmprogbExemplar = Copy("10101010111100", wmprogb)

  // Termine
  val ausleihtag   = LocalDate.of(2026, 12, 1)
  val rueckgabetag = LocalDate.of(2027, 2, 1)
  val abholtag     = LocalDate.of(2027, 2, 11)

  // Hilfsfunktionen, damit die Aufrufe unten kurz bleiben
  def ausleihen(c: Copy, m: Member, am: LocalDate): Unit =
    verleihungAnzeigen(bib.lend(c, m, am, librarian))
  def bereitgehaltenFuer: Option[String] =
    bib.heldFor(dbbdwExemplar).map(_.name)

  // Mitglieder anmelden und nachschlagen
  bib.register(ada)
  bib.register(prof)
  println(s"Mitglied mit Ausweis 1: ${bib.findMember(CardId(1)).map(_.name)}")
  println(s"Mitglied mit Ausweis 2: ${bib.findMember(CardId(2)).map(_.name)}")

  // Ada leiht aus, der Prof wird abgelehnt und merkt das Buch vor
  ausleihen(dbbdwExemplar, ada, ausleihtag)
  ausleihen(dbbdwExemplar, prof, ausleihtag)
  val vormerkung = bib.reserve(dbbdw.isbn, prof, ausleihtag)
  println(s"${vormerkung.member.name} merkt ${dbbdw.title} am ${vormerkung.date} vor")

  // Ein Buch aus dem Semesterapparat wird nicht verliehen
  ausleihen(wmprogbExemplar, ada, ausleihtag)

  // Ada gibt verspätet zurück, das Exemplar wird für den Prof bereitgehalten
  println(s"Vor der Rückgabe bereitgehalten für: ${bereitgehaltenFuer}")
  val gebuehr = bib.giveBack(dbbdwExemplar, rueckgabetag, librarian)
  println(s"Säumnisgebühr bei Rückgabe am ${rueckgabetag}: ${gebuehr}")
  println(s"Nach der Rückgabe bereitgehalten für: ${bereitgehaltenFuer}")

  // Nur der Prof darf das bereitgehaltene Exemplar ausleihen
  ausleihen(dbbdwExemplar, ada, abholtag)
  ausleihen(dbbdwExemplar, prof, abholtag)
  println(s"Nach der Ausleihe bereitgehalten für: ${bereitgehaltenFuer}")

def verleihungAnzeigen(loan: Try[Loan]): Unit =
  loan match
    case Success(l) => println(summon[Show[Loan]].show(l))
    case Failure(e) => println(e)
