//Typen Klasse, die eine String basierte Möglichkeit zur anzeige für generische Typen bereitstellen möchte
trait Show[A]:
  def show(a: A): String
//Instanz für Loan die genutzt wird um die Typ spezifischen Daten zum zeigen bereit zu stellen
given Show[Loan]:
  def show(l: Loan) =
    s"${l.member.name} leiht ${l.copy.book.title}, mit dem Barcode ${l.copy.barcode} von ${l.loanDate} bis ${l.dueDate} aus"
