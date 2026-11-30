package hochschule

// Aufgabe 12: dokumentierte Collection-Klasse
//
// Tests:           ./mill test
// Doku erzeugen:   ./mill __.docJar
//                  danach out/scalaDocGenerated.dest/javadoc/index.html öffnen

/** Ein Kursverzeichnis ordnet einem Kurs eine Menge an Studenten zu.
  *
  * Über [[studentenIn]] lassen sich die Studenten eines Kurses wieder abrufen. [[einschreiben]] erzeugt ein neues Kursverzeichnis auf Basis des alten mit einem
  * neu eingeschriebenen Studenten, und [[inBeiden]] findet heraus, welche Studenten in zwei Kursen des Kursverzeichnisses vorkommen.
  *
  * Es gibt keine Setter, da ein Kursverzeichnis unveränderlich (immutable) ist. Änderungen entstehen, indem ein neues Kursverzeichnis angelegt wird, in dem
  * neue Studenten in vorhandene oder noch nicht existierende Kurse eingeschrieben sind.
  *
  * @constructor
  *   erzeugt ein Kursverzeichnis aus einer vorhandenen Zuordnung von Kursen zu Studenten
  * @param einschreibungen
  *   das Mapping, das Kurse auf Mengen von Studenten abbildet
  */
class Kursverzeichnis(einschreibungen: Map[Kurs, Set[Student]]):

  // ---- 1 ----

  /** Liefert die eingeschriebenen Studenten für den übergebenen Kurs.
    *
    * @param kurs
    *   der Kurs, dessen eingeschriebene Studenten geliefert werden
    * @return
    *   eine Menge (Set) an Studenten, welche in diesem Kurs eingeschrieben sind; ein leeres Set, wenn der Kurs nicht im Verzeichnis steht, weil für einen nicht
    *   existierenden Kurs auch kein Student eingeschrieben sein kann
    * @example
    *   {{{
    * val philip = Student(318582, "Philip", "Meckel", "ph521mec@htwg-konstanz.de", Studiengang.AIN, 2)
    * val pt1 = Hochschule.pt1
    * val verzeichnis = Kursverzeichnis(Map(pt1 -> Set(philip)))
    * val eingeschrieben = verzeichnis.studentenIn(pt1) // gibt Set(philip) zurück
    * val niemand = verzeichnis.studentenIn(Hochschule.dbs1) // gibt Set() zurück
    *   }}}
    */
  def studentenIn(kurs: Kurs): Set[Student] = einschreibungen.getOrElse(kurs, Set[Student]())

  // ---- 2 ----

  /** Gibt ein neues, verändertes Kursverzeichnis auf Basis des alten zurück, in dem der Student im Kurs eingeschrieben ist.
    *
    * Besteht für den Kurs schon ein Eintrag, wird dessen Menge der eingeschriebenen Studenten um den neuen Studenten erweitert. Existiert der Kurs noch nicht,
    * wird er samt dem neuen Studenten im zurückgegebenen Kursverzeichnis angelegt. Ist der Student in dem Kurs bereits eingeschrieben, ändert sich nichts, da
    * eine Menge Duplikate wegwirft. Das Verzeichnis, auf dem die Methode aufgerufen wird, bleibt unverändert.
    *
    * @param student
    *   der Student, der eingeschrieben wird
    * @param kurs
    *   der Kurs, in den der Student eingeschrieben wird
    * @return
    *   das neue Kursverzeichnis mit der zusätzlichen Einschreibung
    * @example
    *   {{{
    * val philip = Student(318582, "Philip", "Meckel", "ph521mec@htwg-konstanz.de", Studiengang.AIN, 2)
    * val leer = Kursverzeichnis(Map.empty)
    * val neu = leer.einschreiben(philip, Hochschule.pt1)
    * neu.studentenIn(Hochschule.pt1)  // gibt Set(philip) zurück
    * leer.studentenIn(Hochschule.pt1) // gibt weiterhin Set() zurück
    *   }}}
    */
  def einschreiben(student: Student, kurs: Kurs): Kursverzeichnis =
    Kursverzeichnis(einschreibungen.updated(kurs, studentenIn(kurs) + student))

  // ---- 3 ----

  /** Liefert die Schnittmenge der eingeschriebenen Studenten zweier Kurse, also alle Studenten, die sowohl in `k1` als auch in `k2` vorkommen.
    *
    * Ist mindestens eine der beiden Mengen leer, ist auch die Schnittmenge leer. Das gilt ebenso für einen Kurs, der nicht im Verzeichnis steht.
    *
    * @param k1
    *   der erste Kurs
    * @param k2
    *   der zweite Kurs
    * @return
    *   die Menge der Studenten, die in beiden Kursen eingeschrieben sind; die leere Menge, wenn es keine solchen Studenten gibt
    * @example
    *   {{{
    * val philip = Student(318582, "Philip", "Meckel", "ph521mec@htwg-konstanz.de", Studiengang.AIN, 2)
    * val verzeichnis = Kursverzeichnis(Map.empty)
    *   .einschreiben(philip, Hochschule.pt1)
    *   .einschreiben(philip, Hochschule.pt2)
    * verzeichnis.inBeiden(Hochschule.pt1, Hochschule.pt2)  // gibt Set(philip) zurück
    * verzeichnis.inBeiden(Hochschule.pt1, Hochschule.dbs1) // gibt Set() zurück
    *   }}}
    */
  def inBeiden(k1: Kurs, k2: Kurs): Set[Student] = studentenIn(k1).intersect(studentenIn(k2))
