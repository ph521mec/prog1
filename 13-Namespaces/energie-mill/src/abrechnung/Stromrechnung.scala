package abrechnung

import squants.energy.Energy
import squants.market.*
import energy.Metering.*
import energy.Units.*

// Aufgabe 13, Teil 3: An energy bill from meter readings
//
// Berechnet aus zwei Zählerständen den Verbrauch und daraus den Rechnungsbetrag.
// Die Schreibweise 0.35.usd / 1.kWh kommt von den Extensions aus energy.Units.
//
// Tests:  ./mill test.testOnly RechnungTests

object Stromrechnung:

  // Beispielkurs von der Folie "Worked Example: A Bill in EUR and USD": 1 EUR = 1.10 USD
  given MoneyContext =
    MoneyContext(EUR, defaultCurrencySet, List(CurrencyExchangeRate(EUR(1), USD(1.10))))

  // Verbrauch zwischen zwei Zählerständen
  def verbrauch(januar: Reading, dezember: Reading): Energy = dezember.since(januar)

  // Gesamtbetrag: Arbeitspreis (0,35 USD je kWh) mal Verbrauch, plus Grundgebühr (12 EUR je Monat, 12 Monate)
  def gesamtbetrag(verbrauch: Energy): Money = (0.35.usd / 1.kWh) * verbrauch + (12.eur * 12)
