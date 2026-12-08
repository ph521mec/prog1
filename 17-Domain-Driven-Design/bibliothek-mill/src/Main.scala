import java.time.LocalDate
import scala.util.Try
import scala.util.Success
import scala.util.Failure
@main def main(): Unit =
  val bib         = Circulation()
  val librarian   = Librarian("1", "Der Bibliothekar Maier")
  val ada         = Student(CardId(1), "Ada Lovelace", MatriculationNumber(123))
  val prof        = Staff(CardId(2), "Prof. Marko Boger")
  val dbbdw: Book =
    Book(Isbn("1111-1111-11111-4"), "Das beste Buch der Welt", Shelving.Lending)
  val wmprogb: Book =
    Book(Isbn("2222-2222-22222-5"), "Wie man Prog besteht", Shelving.CourseReserve)
  val dbbdwExemplar: Copy   = Copy("01010101000011", dbbdw)
  val wmprogbExemplar: Copy = Copy("10101010111100", wmprogb)
  bib.register(ada)
  bib.register(prof)
  println(s"Mitglied mit Ausweis 1: ${bib.findMember(CardId(1)).map(_.name)}")
  println(s"Mitglied mit Ausweis 2: ${bib.findMember(CardId(2)).map(_.name)}")
  verleihungAnzeigen(bib.lend(dbbdwExemplar, ada, LocalDate.of(2026, 12, 1), librarian))
  verleihungAnzeigen(bib.lend(dbbdwExemplar, prof, LocalDate.of(2026, 12, 1), librarian))
  val vormerkung = bib.reserve(dbbdw.isbn, prof, LocalDate.of(2026, 12, 1))
  println(s"${vormerkung.member.name} merkt ${dbbdw.title} am ${vormerkung.date} vor")
  verleihungAnzeigen(bib.lend(wmprogbExemplar, ada, LocalDate.of(2026, 12, 1), librarian))
  println(s"Vor der Rückgabe bereitgehalten für: ${bib.heldFor(dbbdwExemplar).map(_.name)}")
  val gebuehr = bib.giveBack(dbbdwExemplar, LocalDate.of(2027, 2, 1), librarian)
  println(s"Säumnisgebühr bei Rückgabe am 2027-02-01: ${gebuehr}")
  println(s"Nach der Rückgabe bereitgehalten für: ${bib.heldFor(dbbdwExemplar).map(_.name)}")
  verleihungAnzeigen(bib.lend(dbbdwExemplar, ada, LocalDate.of(2027, 2, 10), librarian))
  verleihungAnzeigen(bib.lend(dbbdwExemplar, prof, LocalDate.of(2027, 2, 11), librarian))
  println(s"Nach der Ausleihe bereitgehalten für: ${bib.heldFor(dbbdwExemplar).map(_.name)}")

def verleihungAnzeigen(loan: Try[Loan]): Unit =
  loan match
    case Success(l) => println(summon[Show[Loan]].show(l))
    case Failure(e) => println(e)
