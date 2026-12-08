//value Object für den Mitgliedsausweis
case class CardId(value: Int):
  require(value > 0, "muss positiv sein")

//Abstrakte Entität, welche zum ausleihen befähigt, Gleichheit bei gleicher CardId
trait Member:
  def id: CardId
  def name: String
  def loanDays: Int
  override def equals(that: Any): Boolean =
    that match
      case m: Member => this.id == m.id
      case _         => false
  override def hashCode(): Int = this.id.hashCode()

//value Object für die Matrikelnummer
case class MatriculationNumber(value: Int):
  require(value > 0, "muss positiv sein")

//Entität Student mit Matrikelnummer und Buchausweis welcher durch Member zum ausleihen befähigt wird
class Student(val id: CardId, val name: String, val matNo: MatriculationNumber) extends Member:
  val loanDays = 28

//Entität Mitarbeiter mit Buchausweis welcher durch Member zum ausleihen befähigt wird
class Staff(val id: CardId, val name: String) extends Member:
  val loanDays = 90
