package hochschule

enum Wochentag:
  case Montag, Dienstag, Mittwoch, Donnerstag, Freitag

case class Kurs(
    titel: String,
    ects: Int,
    semester: Int,
    tage: List[Wochentag],
    teilnehmer: List[Student],
    dozent: Professor
)
