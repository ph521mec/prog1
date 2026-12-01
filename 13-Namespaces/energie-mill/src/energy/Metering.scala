package energy

import squants.energy.{Energy, KilowattHours}

// Aufgabe 13, Teil 3: von der Folie "Opaque Type: Meter Readings" übernommen.
// Ein Zählerstand (Reading) ist eine Energy, die nie negativ ist und die man
// nicht mit einem anderen Zählerstand addieren kann.

object Metering:
  opaque type Reading = Energy // innerhalb von Metering gilt: Reading == Energy
  object Reading:
    def apply(kWh: Double): Reading =
      require(kWh >= 0, "a meter reading is never negative")
      KilowattHours(kWh)
  extension (r: Reading) def since(earlier: Reading): Energy = r - earlier
