# Rekonstruktion des Ausgangsstands für Aufgabe 20

- **Warum:** Die Aufgabenfolie verlangt `v20-db`, `sbt "runMain hochschule.lecture20"` und `hochschule.db`. Für das Hochschule-Beispiel ist das nicht veröffentlicht: Im Kurs-Repo ist `SqlRepository` nur ein Platzhalter im Speicher, den Tag `v20-db` gibt es nur im älteren Segel-Logbuch-Repo `markoboger/saillog`.
- **Was:** Der Ausgangsstand (echtes `SqlRepository` mit ScalaSql und SQLite, Tabellen, `showSql`) wurde mit KI-Unterstützung aus dem Material des Dozenten rekonstruiert: Code der Folien von Deck 20, `Lecture20.scala` aus dem Kurs-Repo und das Muster aus `saillog@v20-db`.
- **Grundlage:** Ankündigung von Tutor „Ali“ im Kurs-Discord (#allgemein, 08.12.2026): Ab der Abgabe Files + Databases darf KI zur Unterstützung genutzt werden.
- **Eigene Lösung:** Die fünf Aufgabenpunkte habe ich auf diesem Stand selbst bearbeitet: `ectsPerSemester` und `coursesOfProgram` (jeweils im Trait und als SQL-Override), die Belege in `showSql`, die `JOIN`-Abfrage in `sqlite3` und das Lesen aller Studierenden mit einer Abfrage in `courses`.
- **Abweichung:** Mill statt sbt, also `./mill run` und `./mill runMain hochschule.showSql`.
