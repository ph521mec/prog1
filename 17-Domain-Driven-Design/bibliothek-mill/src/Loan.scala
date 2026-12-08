import java.time.LocalDate

//Value Object für die Leihgebühr, in dem Beträge als ganze Centbeträge gespeichert werden um Fließkomma Ungenauigkeiten zu vermeiden
case class Money(cents: Long):
  require(cents >= 0, "Leihgebühr darf nicht negativ sein")
  def +(o: Money): Money =
    Money(this.cents + o.cents)

//Value Object Loan für die Verleihung eines Buches, erfasst den Leihenden, sowie die Rahmendaten und den bearbeitenden Bibliothekar
case class Loan(
    copy: Copy,
    member: Member,
    loanDate: LocalDate,
    dueDate: LocalDate,
    processedBy: Librarian
)

//Value Object Reservation für das eintragen eines Buches, von welchem alle Exemplare aktuell verliehen sind
case class Reservation(isbn: Isbn, member: Member, date: LocalDate)
