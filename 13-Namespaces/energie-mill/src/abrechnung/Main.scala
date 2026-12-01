package abrechnung

import energy.Metering.Reading

// Aufgabe 13: Ausgabe zu Teil 2 und Teil 3. Start: ./mill run

// Teil 2: die eigenen Extensions MWh, minutes und chf, benutzt über import energy.Units.*
def printEinheiten1(): Unit =
  import energy.Units.*
  println(3.MWh)
  println(90.minutes)
  println(80.20.chf.toFormattedString)

// Teil 2: dieselben Extensions, benutzt über einen umbenannten Import
def printEinheiten2(): Unit =
  import energy.Units.{MWh as megawattstunden, minutes as minuten, chf as franken}
  println(3.megawattstunden)
  println(90.minuten)
  println(80.20.franken.toFormattedString)

// Teil 3: Rechnung aus den Zählerständen von Januar und Dezember, Betrag in EUR und in USD.
// Kontrollwerte von der Folie: 3500 kWh (Wärmepumpe, 2 kW * 1750 h) ergeben €1257.64 und $1383.40
def printRechnungEurUsd(): Unit =

  import Stromrechnung.given
  import squants.market.EUR
  import squants.market.USD

  val januar: Reading   = Reading(3000)
  val dezember: Reading = Reading(6500)
  val verbrauchJahr     = Stromrechnung.verbrauch(januar, dezember)
  val gesamtJahr        = Stromrechnung.gesamtbetrag(verbrauchJahr)
  println(s"Der Jahresverbrauch beträgt: $verbrauchJahr")
  println(
    s"Der Gesamtbetrag beträgt: ${gesamtJahr.in(EUR).toFormattedString} / ${gesamtJahr.in(USD).toFormattedString}"
  )

@main def main(): Unit =
  printEinheiten1()
  printEinheiten2()
  printRechnungEurUsd()
