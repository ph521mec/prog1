package hochschule

case class Student(
    matrikelnummer: Int,
    vorname: String,
    nachname: String,
    email: String,
    studiengang: Hochschule.Studiengang,
    semester: Int
)
