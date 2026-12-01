package energy

import squants.energy.{Energy, KilowattHours, MegawattHours, Kilowatts, Power}
import squants.market.{EUR, Money, USD, CHF}
import squants.time.{Hours, Time, Minutes}

// Aufgabe 13, Teil 2: Units and namespaces
//
// Einheiten-Schreibweise für Zahlen, z. B. 3500.kWh oder 0.35.usd.
// kWh, kW, hours, eur und usd stammen von der Folie "Our Own Unit Syntax: Extension Methods",
// MWh, minutes und chf sind eigene Ergänzungen.
//
// Tests:  ./mill test.testOnly EinheitenTests

object Units:
  extension (n: Int)
    def kWh: Energy = KilowattHours(n)
    def kW: Power   = Kilowatts(n)
    def hours: Time = Hours(n)
    def eur: Money  = EUR(n)

    // eigene Ergänzungen: Megawattstunden und Minuten
    def MWh: Energy   = MegawattHours(n)
    def minutes: Time = Minutes(n)

  extension (d: Double)
    def eur: Money = EUR(d)
    def usd: Money = USD(d)

    // eigene Ergänzung: Schweizer Franken
    def chf: Money = CHF(d)
