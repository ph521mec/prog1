import java.time.LocalDate
import scala.util.Try
import scala.util.Success
import scala.util.Failure
import scala.collection.immutable.Queue
import java.time.temporal.ChronoUnit

//Exception die auftritt wenn ein aktuell verliehenes Exemplar erneut ausgeliehen wird
class AlreadyOnLoan(copy: Copy)
    extends IllegalStateException(
      s"Das Exemplar ${copy.barcode} des Buches ${copy.book.title} ist aktuell bereits verliehen"
    )

//Exception die auftritt wenn versucht wird ein nicht verleihbares Buch zu verleihen
class NotLendable(copy: Copy, reason: String)
    extends IllegalStateException(
      s"Das Exemplar ${copy.barcode} des Buches ${copy.book.title} kann nicht verliehen werden. Grund: ${reason}"
    )

//Aggregate Root der dafür sorgt dass alle Funktionen des ausleihens zentral über diese Stelle laufen
class Circulation:
  private var mitglieder: Map[CardId, Member]    = Map()
  private var verleihungen: Map[Copy, Loan]      = Map()
  private var reservierungen: Queue[Reservation] = Queue()
  private var bereitgehalten: Map[Copy, Member]  = Map()

  def register(m: Member): Unit              = mitglieder = mitglieder.updated(m.id, m)
  def findMember(id: CardId): Option[Member] = mitglieder.get(id)
  def lend(c: Copy, m: Member, today: LocalDate, by: Librarian): Try[Loan] =

    if verleihungen.contains(c) then Failure(AlreadyOnLoan(c))
    else if c.book.shelving != Shelving.Lending then
      Failure(NotLendable(c, s"Das Buch ist Teil der Gruppe: ${c.book.shelving}"))
    else
      heldFor(c) match
        case Some(anderer) if anderer != m =>
          Failure(NotLendable(c, s"Das Buch wird gehalten für: ${anderer.name}"))
        case _ =>
          val loan = Loan(c, m, today, today.plusDays(m.loanDays), by)
          verleihungen = verleihungen.updated(c, loan)
          bereitgehalten = bereitgehalten.removed(c)
          Success(loan)

  def reserve(isbn: Isbn, m: Member, today: LocalDate): Reservation =
    val reservierung = Reservation(isbn, m, today)
    reservierungen = reservierungen.enqueue(reservierung)
    reservierung

  def giveBack(c: Copy, returned: LocalDate, by: Librarian): Option[Money] =

    verleihungen.get(c) match
      case Some(loan) =>
        val differenz = ChronoUnit.DAYS.between(loan.dueDate, returned)
        verleihungen = verleihungen.removed(c)

        reservierungen.find(r => r.isbn == c.book.isbn) match
          case Some(res) =>
            bereitgehalten = bereitgehalten.updated(c, res.member)
            reservierungen = reservierungen.filterNot(r => r == res)
          case _ =>
        if differenz > 0 then Some(Money(50 * differenz)) else None
      case _ => None

  def heldFor(c: Copy): Option[Member] = bereitgehalten.get(c)
