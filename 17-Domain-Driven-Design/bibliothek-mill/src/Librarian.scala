//Entität Bibliothekar, welcher die Bücher verleiht und die Ausleihungen bearbeitet (kein Ausleihfähiger Member)
//Gleichheit bei gleicher staffId
class Librarian(val staffId: String, val name: String):
  override def equals(that: Any): Boolean =
    that match
      case l: Librarian => this.staffId == l.staffId
      case _            => false
  override def hashCode(): Int = this.staffId.hashCode()
