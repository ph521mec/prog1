package hochschule

enum Studiengang:
  case AIN, WIN

case class Student(
    matrikelnummer: Int,
    vorname: String,
    nachname: String,
    email: String,
    studiengang: Studiengang,
    semester: Int
)
