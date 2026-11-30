package hochschule

object Hochschule:

  val name: String = "HTWG Konstanz"

  enum Studiengang:
    case AIN, WIN

  import Wochentag.*

  val studenten: List[Student] = List(
    Student(318582, "Philip", "Meckel", "ph521mec@htwg-konstanz.de", Studiengang.AIN, 2)
  )

  val boger   = Professor("Marko", "Boger", "marko.boger@htwg-konstanz.de")
  val haase   = Professor("Oliver", "Haase", "oliver.haase@htwg-konstanz.de")
  val eck     = Professor("Oliver", "Eck", "eck@htwg-konstanz.de")
  val schoppa = Professor("Irenäus", "Schoppa", "irenaeus.schoppa@htwg-konstanz.de")
  val seepold = Professor("Ralf", "Seepold", "ralf.seepold@htwg-konstanz.de")

  val g240 = Raum(Gebaeude.G, 240)
  val f023 = Raum(Gebaeude.F, 23)

  val pt1  = Kurs("PT1", 8, 1, List(Dienstag, Mittwoch), studenten, boger)
  val pt2  = Kurs("PT2", 7, 2, List(Mittwoch, Donnerstag), studenten, haase)
  val dbs1 = Kurs("DBS1", 5, 2, List(Donnerstag), studenten, eck)
  val digi = Kurs("DIGI", 8, 1, List(Dienstag, Mittwoch, Donnerstag), studenten, schoppa)
  val sypr = Kurs("SYPR", 6, 2, List(Freitag), studenten, seepold)

  val belegungen: List[(Kurs, Raum)] = List(
    (pt1, g240),
    (pt2, f023),
    (dbs1, f023),
    (digi, g240),
    (sypr, f023)
  )
