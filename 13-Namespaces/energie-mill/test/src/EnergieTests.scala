import energy.Units.*
import energy.Metering.*
import abrechnung.Stromrechnung
import abrechnung.Stromrechnung.given
import squants.energy.{KilowattHours, MegawattHours}
import squants.market.{CHF, EUR, USD}
import squants.time.{Hours, Minutes}

// Tests zu Aufgabe 13.
//
// Teil 2 testen:  ./mill test.testOnly EinheitenTests
// Teil 3 testen:  ./mill test.testOnly RechnungTests
// Alles testen:   ./mill test
//
// Ausgabe:  +  bestanden    X  fehlgeschlagen

// Teil 2: die drei eigenen Extensions im Objekt Units
class EinheitenTests extends munit.FunSuite {
  test("MWh: 5.MWh sind 5 Megawattstunden") {
    assertEquals(5.MWh, MegawattHours(5))
  }
  test("MWh: 2.MWh sind dasselbe wie 2000.kWh") {
    assertEquals(2.MWh, 2000.kWh)
  }
  test("minutes: 30.minutes sind 30 Minuten") {
    assertEquals(30.minutes, Minutes(30))
  }
  test("minutes: 90.minutes sind anderthalb Stunden") {
    assertEquals(90.minutes, Hours(1.5))
  }
  test("chf: 9.5.chf sind 9,50 Schweizer Franken") {
    assertEquals(9.5.chf, CHF(9.5))
  }
  test("chf: die Währung ist CHF und nicht EUR") {
    assertEquals(9.5.chf.currency, CHF)
  }
}

// Teil 3: Verbrauch aus Zählerständen und Gesamtbetrag der Rechnung
class RechnungTests extends munit.FunSuite {
  val januar   = Reading(12400)
  val dezember = Reading(15900)

  test("verbrauch: Beispiel von der Folie, 3500 kWh") {
    assertEquals(Stromrechnung.verbrauch(januar, dezember), KilowattHours(3500))
  }
  test("verbrauch: gleicher Zählerstand ergibt 0 kWh") {
    assertEquals(Stromrechnung.verbrauch(januar, januar), KilowattHours(0))
  }

  test("gesamtbetrag: Wärmepumpe in EUR, Kontrolle von der Folie") {
    val betrag = Stromrechnung.gesamtbetrag(2.kW * 1750.hours)
    assertEqualsDouble(betrag.to(EUR).toDouble, 1257.64, 0.005)
  }
  test("gesamtbetrag: Wärmepumpe in USD, Kontrolle von der Folie") {
    val betrag = Stromrechnung.gesamtbetrag(2.kW * 1750.hours)
    assertEqualsDouble(betrag.to(USD).toDouble, 1383.40, 0.005)
  }
  test("gesamtbetrag: ohne Verbrauch bleibt die Grundgebühr von 144 EUR") {
    val betrag = Stromrechnung.gesamtbetrag(KilowattHours(0))
    assertEqualsDouble(betrag.to(EUR).toDouble, 144.0, 0.005)
  }
  test("gesamtbetrag: aus den Zählerständen von Januar und Dezember") {
    val betrag = Stromrechnung.gesamtbetrag(Stromrechnung.verbrauch(januar, dezember))
    assertEqualsDouble(betrag.to(EUR).toDouble, 1257.64, 0.005)
  }
}
