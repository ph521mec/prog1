//Value Object für die internationale Standardbuchnummer
case class Isbn(value: String):
  require(value.nonEmpty, "darf nicht leer sein")
//Value Object für die Ausleih(un)möglichkeiten
enum Shelving:
  case Lending, CourseReserve, ReadingRoom

//Value Object für eine Buchausgabe, von welcher mehrere Exemplare/Instanzen existieren können
case class Book(isbn: Isbn, title: String, shelving: Shelving)

//Entität Copy die ein Exemplar eines Buches darstellt, Gleichheit bei gleichem Barcode
class Copy(val barcode: String, val book: Book):
  override def equals(that: Any): Boolean =
    that match
      case c: Copy => this.barcode == c.barcode
      case _       => false
  override def hashCode(): Int = this.barcode.hashCode()
