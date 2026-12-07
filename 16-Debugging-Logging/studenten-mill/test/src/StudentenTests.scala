// Tests zu Aufgabe 16.
//
// Alles testen:  ./mill test
import java.time.LocalDate
import StudentenImport.parseLine
import scala.util.Success

class StudentenTests extends munit.FunSuite {

  test("validMatrikel akzeptiert korrekte Eingabe"):
    val in       = StudentInput("1234", "student@test.de", "2026-01-01")
    val obtained = in.validMatrikel
    val expected = Some(1234)
    assertEquals(obtained, expected)

  test("validMatrikel akzeptiert keine Buchstaben"):
    val in       = StudentInput("1234a", "student@test.de", "2026-01-01")
    val obtained = in.validMatrikel
    val expected = None
    assertEquals(obtained, expected)

  test("validEmail akzeptiert korrekte Eingabe"):
    val in       = StudentInput("1234", "student@test.de", "2026-01-01")
    val obtained = in.validEmail
    val expected = Some("student@test.de")
    assertEquals(obtained, expected)

  test("validEmail akzeptiert keine Email ohne @"):
    val in       = StudentInput("1234", "studenttest.de", "2026-01-01")
    val obtained = in.validEmail
    val expected = None
    assertEquals(obtained, expected)

  test("parseLine produziert aus einer korrekt geformten Zeile einen StudentenInput mit 3 Werten"):
    val obtained = parseLine("1234,student@test.de,2026-01-01")
    val expected = Success(StudentInput("1234", "student@test.de", "2026-01-01"))
    assertEquals(obtained, expected)

  test("parseLine produziert einen Failure wenn nur 2 Kommagetrennte Felder existieren"):
    val obtained = parseLine("student@test.de,2026-01-01")
    assert(obtained.isFailure)

}
