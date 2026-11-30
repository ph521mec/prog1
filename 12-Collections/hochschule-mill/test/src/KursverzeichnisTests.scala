import hochschule.*

// Tests zu Aufgabe 12, eine Klasse je Methode.
//
// Eine Methode testen:  ./mill test.testOnly StudentenInTests
// Alles testen:         ./mill test
//
// Ausgabe:  +  bestanden    X  fehlgeschlagen    "skipped"  Methode ist noch ein ???

// Tests zu Methoden, die noch ein ??? sind, werden übersprungen statt als Fehler gezählt.
trait OffeneUeberspringen extends munit.FunSuite {
  // Ein ??? wirft NotImplementedError; im Test kommt er verpackt als "cause" an.
  private def istOffen(e: Throwable): Boolean =
    e.isInstanceOf[NotImplementedError] || e.getCause.isInstanceOf[NotImplementedError]

  override def munitTestTransforms: List[TestTransform] =
    super.munitTestTransforms :+ new TestTransform(
      "offene Methoden überspringen",
      test =>
        test.withBodyMap(
          _.recover {
            case e if istOffen(e) => assume(false, "noch nicht implementiert")
          }(using munitExecutionContext)
        )
    )
}

// Drei Studenten und ein Verzeichnis, das in allen Tests als Ausgangslage dient:
//   PT1  -> Anna, Ben
//   PT2  -> Ben, Cem
//   DBS1 -> niemand (steht drin, aber mit leerer Menge)
//   DIGI und SYPR stehen gar nicht im Verzeichnis
object Beispiel {
  import Hochschule.Studiengang.*

  val anna = Student(1, "Anna", "Arnold", "anna@htwg-konstanz.de", AIN, 1)
  val ben  = Student(2, "Ben", "Berger", "ben@htwg-konstanz.de", AIN, 1)
  val cem  = Student(3, "Cem", "Celik", "cem@htwg-konstanz.de", WIN, 2)

  val pt1  = Hochschule.pt1
  val pt2  = Hochschule.pt2
  val dbs1 = Hochschule.dbs1
  val digi = Hochschule.digi

  val verzeichnis = Kursverzeichnis(
    Map(
      pt1  -> Set(anna, ben),
      pt2  -> Set(ben, cem),
      dbs1 -> Set.empty[Student]
    )
  )
}

import Beispiel.*

class StudentenInTests extends munit.FunSuite with OffeneUeberspringen {
  test("studentenIn Kurs mit zwei Studenten") {
    assertEquals(verzeichnis.studentenIn(pt1), Set(anna, ben))
  }
  test("studentenIn anderer Kurs") {
    assertEquals(verzeichnis.studentenIn(pt2), Set(ben, cem))
  }
  test("studentenIn Kurs ohne Studenten") {
    assertEquals(verzeichnis.studentenIn(dbs1), Set.empty[Student])
  }
  test("studentenIn Kurs, der nicht im Verzeichnis steht, ergibt die leere Menge") {
    assertEquals(verzeichnis.studentenIn(digi), Set.empty[Student])
  }
  test("studentenIn leeres Verzeichnis") {
    assertEquals(Kursverzeichnis(Map.empty).studentenIn(pt1), Set.empty[Student])
  }
}

class EinschreibenTests extends munit.FunSuite with OffeneUeberspringen {
  test("einschreiben fügt den Studenten zum Kurs hinzu") {
    assertEquals(verzeichnis.einschreiben(cem, pt1).studentenIn(pt1), Set(anna, ben, cem))
  }
  test("einschreiben lässt das ursprüngliche Verzeichnis unverändert") {
    verzeichnis.einschreiben(cem, pt1)
    assertEquals(verzeichnis.studentenIn(pt1), Set(anna, ben))
  }
  test("einschreiben lässt die anderen Kurse unverändert") {
    assertEquals(verzeichnis.einschreiben(cem, pt1).studentenIn(pt2), Set(ben, cem))
  }
  test("einschreiben in einen Kurs, der noch nicht im Verzeichnis steht") {
    assertEquals(verzeichnis.einschreiben(anna, digi).studentenIn(digi), Set(anna))
  }
  test("einschreiben in ein leeres Verzeichnis") {
    assertEquals(Kursverzeichnis(Map.empty).einschreiben(anna, pt1).studentenIn(pt1), Set(anna))
  }
  test("einschreiben desselben Studenten zweimal zählt nur einmal") {
    val zweimal = verzeichnis.einschreiben(cem, pt1).einschreiben(cem, pt1)
    assertEquals(zweimal.studentenIn(pt1), Set(anna, ben, cem))
  }
  test("einschreiben mehrerer Studenten nacheinander") {
    val neu = Kursverzeichnis(Map.empty).einschreiben(anna, digi).einschreiben(ben, digi)
    assertEquals(neu.studentenIn(digi), Set(anna, ben))
  }
}

class InBeidenTests extends munit.FunSuite with OffeneUeberspringen {
  test("inBeiden ein gemeinsamer Student") {
    assertEquals(verzeichnis.inBeiden(pt1, pt2), Set(ben))
  }
  test("inBeiden die Reihenfolge der Kurse ist egal") {
    assertEquals(verzeichnis.inBeiden(pt2, pt1), Set(ben))
  }
  test("inBeiden kein gemeinsamer Student") {
    assertEquals(verzeichnis.inBeiden(pt1, dbs1), Set.empty[Student])
  }
  test("inBeiden ein Kurs steht nicht im Verzeichnis") {
    assertEquals(verzeichnis.inBeiden(pt1, digi), Set.empty[Student])
  }
  test("inBeiden zweimal derselbe Kurs ergibt alle seine Studenten") {
    assertEquals(verzeichnis.inBeiden(pt1, pt1), Set(anna, ben))
  }
}
