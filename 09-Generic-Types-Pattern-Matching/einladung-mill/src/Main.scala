import hochschule.*

val meckel = Student(
  318582,
  "Philip",
  "Meckel",
  "ph521mec@htwg-konstanz.de",
  Studiengang.AIN,
  2
)

val boger = Professor("Marko", "Boger", "marko.boger@htwg-konstanz.de")
val schoppa =
  Professor("Irenäus", "Schoppa", "irenaeus.schoppa@htwg-konstanz.de")

val empfaenger = List[Any](meckel, boger, schoppa)

def einladung[T](empfaenger: T): String =

  val begrüßung =
    empfaenger match
      case s: Student   => s.vorname
      case p: Professor => "Prof. " + p.nachname
      case _            => "niemand"

  val anrede =
    empfaenger match
      case s: Student   => "dich"
      case p: Professor => "Sie"
      case _            => "niemand"

  s"""Guten Tag $begrüßung,
     |gerne möchten wir $anrede nächste Woche am 10.10.2033
     |zu einem schönen Kaffeekränzchen im Serverraum einladen
   """.stripMargin

@main def main() =
  empfaenger.foreach(x => println(einladung(x)))
