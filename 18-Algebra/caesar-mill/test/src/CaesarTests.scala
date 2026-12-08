// Tests zu Aufgabe 18.
//
// Alles testen:  ./mill test
import Caesar.{decrypt, encrypt}

class CaesarTests extends munit.FunSuite {

  test("encrypt verschiebt HELLO SCALA mit Shift 3 zu KHOOR VFDOD"):
    val obtained = encrypt("HELLO SCALA", Mod26(3))
    val expected = "KHOOR VFDOD"
    assertEquals(obtained, expected)

  test("decrypt macht aus KHOOR VFDOD mit Shift 3 wieder HELLO SCALA"):
    val obtained = decrypt("KHOOR VFDOD", Mod26(3))
    val expected = "HELLO SCALA"
    assertEquals(obtained, expected)

  test("decrypt(encrypt(m, k), k) == m für HELLO SCALA und Shift 3"):
    val k        = Mod26(3)
    val obtained = decrypt(encrypt("HELLO SCALA", k), k)
    val expected = "HELLO SCALA"
    assertEquals(obtained, expected)

  test("decrypt(encrypt(m, k), k) == m für Guten Tag und Shift 13"):
    val k        = Mod26(13)
    val obtained = decrypt(encrypt("Guten Tag", k), k)
    val expected = "Guten Tag"
    assertEquals(obtained, expected)

  test("decrypt(encrypt(m, k), k) == m für XYZ und Shift 25"):
    val k        = Mod26(25)
    val obtained = decrypt(encrypt("XYZ", k), k)
    val expected = "XYZ"
    assertEquals(obtained, expected)
}
