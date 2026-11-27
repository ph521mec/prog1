// Tests zu Aufgabe 10, eine Klasse je Teilaufgabe.
//
// Eine Teilaufgabe testen:  ./mill test.testOnly Teil1Tests
// Alles testen:             ./mill test
//
// Ausgabe:  +  bestanden    X  fehlgeschlagen    "skipped"  Funktion ist noch ein ???

// Tests zu Funktionen, die noch ein ??? sind, werden übersprungen statt als Fehler gezählt.
trait OffeneUeberspringen extends munit.FunSuite {
  // Ein ??? wirft NotImplementedError; im Test kommt er verpackt als "cause" an.
  private def istOffen(e: Throwable): Boolean =
    e.isInstanceOf[NotImplementedError] || e.getCause.isInstanceOf[NotImplementedError]

  override def munitTestTransforms: List[TestTransform] =
    super.munitTestTransforms :+ new TestTransform(
      "offene Funktionen überspringen",
      test =>
        test.withBodyMap(
          _.recover {
            case e if istOffen(e) => assume(false, "noch nicht implementiert")
          }(using munitExecutionContext)
        )
    )
}

class Teil1Tests extends munit.FunSuite with OffeneUeberspringen {
  test("digitSum Beispiel von der Folie") {
    assertEquals(digitSum(1234), 10)
  }
  test("digitSum 0") {
    assertEquals(digitSum(0), 0)
  }
  test("digitSum einstellig") {
    assertEquals(digitSum(7), 7)
  }
  test("digitSum 10") {
    assertEquals(digitSum(10), 1)
  }
  test("digitSum 999") {
    assertEquals(digitSum(999), 27)
  }
  test("digitSum mit Nullen in der Mitte") {
    assertEquals(digitSum(100200), 3)
  }
}

class Teil2Tests extends munit.FunSuite with OffeneUeberspringen {
  test("max ein Element") {
    assertEquals(max(List(3)), 3)
  }
  test("max steht vorne") {
    assertEquals(max(List(9, 1, 2)), 9)
  }
  test("max steht in der Mitte") {
    assertEquals(max(List(1, 5, 2)), 5)
  }
  test("max steht hinten") {
    assertEquals(max(List(3, 7)), 7)
  }
  test("max nur negative Zahlen") {
    assertEquals(max(List(-3, -1, -7)), -1)
  }
  test("max kommt mehrfach vor") {
    assertEquals(max(List(4, 4, 2, 4)), 4)
  }
  test("max lange Liste") {
    assertEquals(max((1 to 20).toList), 20)
  }
}

class Teil3Tests extends munit.FunSuite with OffeneUeberspringen {
  test("power hoch 0") {
    assertEqualsDouble(power(2.0, 0), 1.0, 1e-9)
  }
  test("power hoch 1") {
    assertEqualsDouble(power(5.0, 1), 5.0, 1e-9)
  }
  test("power 2 hoch 10") {
    assertEqualsDouble(power(2.0, 10), 1024.0, 1e-9)
  }
  test("power Kommazahl") {
    assertEqualsDouble(power(0.5, 2), 0.25, 1e-9)
  }
  test("power negative Basis") {
    assertEqualsDouble(power(-2.0, 3), -8.0, 1e-9)
  }

  test("sumTo 0") {
    assertEquals(sumTo(0), 0)
  }
  test("sumTo 1") {
    assertEquals(sumTo(1), 1)
  }
  test("sumTo 4") {
    assertEquals(sumTo(4), 10)
  }
  test("sumTo 100 (kleiner Gauss)") {
    assertEquals(sumTo(100), 5050)
  }
  test("sumTo stimmt mit der Gauss-Formel überein") {
    for n <- 0 to 200 do assertEquals(sumTo(n), n * (n + 1) / 2)
  }
}

// Ob eine Funktion wirklich endrekursiv ist, prüft der Compiler über @tailrec.
// Die Tests mit grossen Eingaben zeigen zusätzlich, dass der Stack nicht wächst.
class Teil4Tests extends munit.FunSuite with OffeneUeberspringen {
  test("sumToTail 0") {
    assertEquals(sumToTail(0), 0)
  }
  test("sumToTail 1") {
    assertEquals(sumToTail(1), 1)
  }
  test("sumToTail 100") {
    assertEquals(sumToTail(100), 5050)
  }
  test("sumToTail liefert dasselbe wie die Gauss-Formel") {
    for n <- 0 to 200 do assertEquals(sumToTail(n), n * (n + 1) / 2)
  }
  test("sumToTail grösstes n, dessen Summe noch in einen Int passt") {
    assertEquals(sumToTail(65535), 2147450880)
  }

  test("lengthTail leere Liste") {
    assertEquals(lengthTail(Nil), 0)
  }
  test("lengthTail ein Element") {
    assertEquals(lengthTail(List(1)), 1)
  }
  test("lengthTail drei Elemente") {
    assertEquals(lengthTail(List(7, 8, 9)), 3)
  }
  test("lengthTail Liste von Strings") {
    assertEquals(lengthTail(List("a", "b")), 2)
  }
  test("lengthTail eine Million Elemente ohne StackOverflow") {
    assertEquals(lengthTail(List.fill(1000000)(0)), 1000000)
  }
}

class Teil5Tests extends munit.FunSuite with OffeneUeberspringen {
  test("isPalindrome leerer String") {
    assertEquals(isPalindrome(""), true)
  }
  test("isPalindrome ein Zeichen") {
    assertEquals(isPalindrome("x"), true)
  }
  test("isPalindrome gerade Länge") {
    assertEquals(isPalindrome("anna"), true)
  }
  test("isPalindrome ungerade Länge") {
    assertEquals(isPalindrome("rentner"), true)
  }
  test("isPalindrome zwei verschiedene Zeichen") {
    assertEquals(isPalindrome("ab"), false)
  }
  test("isPalindrome kein Palindrom") {
    assertEquals(isPalindrome("hallo"), false)
  }
  test("isPalindrome aussen gleich, innen verschieden") {
    assertEquals(isPalindrome("abca"), false)
  }

  test("flatten leere Liste") {
    assertEquals(flatten(Nil), Nil)
  }
  test("flatten Beispiel") {
    assertEquals(
      flatten(List(List(1, 2), List(3), List(4, 5))),
      List(1, 2, 3, 4, 5)
    )
  }
  test("flatten eine innere Liste") {
    assertEquals(flatten(List(List(1, 2, 3))), List(1, 2, 3))
  }
  test("flatten leere innere Listen verschwinden") {
    assertEquals(flatten(List(List(1), Nil, List(2), Nil)), List(1, 2))
  }
  test("flatten nur leere innere Listen") {
    assertEquals(flatten(List(Nil, Nil)), Nil)
  }
  test("flatten behält die Reihenfolge") {
    assertEquals(flatten(List(List(3, 1), List(2))), List(3, 1, 2))
  }
}

// Die Beispiele stammen aus den LeetCode-Aufgaben 50, 70, 704 und 46.
class Teil6Tests extends munit.FunSuite with OffeneUeberspringen {
  test("myPow 2 hoch 10") {
    assertEqualsDouble(myPow(2.0, 10), 1024.0, 1e-9)
  }
  test("myPow 2.1 hoch 3") {
    assertEqualsDouble(myPow(2.1, 3), 9.261, 1e-9)
  }
  test("myPow hoch 0") {
    assertEqualsDouble(myPow(7.5, 0), 1.0, 1e-9)
  }
  test("myPow negativer Exponent") {
    assertEqualsDouble(myPow(2.0, -2), 0.25, 1e-9)
  }
  test("myPow negative Basis, ungerader Exponent") {
    assertEqualsDouble(myPow(-2.0, 3), -8.0, 1e-9)
  }
  test("myPow sehr grosser Exponent (braucht das Halbieren)") {
    assertEqualsDouble(myPow(1.0, 2147483647), 1.0, 1e-9)
  }
  test("myPow kleinster Int als Exponent (Überlauf bei -n)") {
    assertEqualsDouble(myPow(2.0, -2147483648), 0.0, 1e-9)
  }

  test("climbStairs 1 Stufe") {
    assertEquals(climbStairs(1), 1)
  }
  test("climbStairs 2 Stufen") {
    assertEquals(climbStairs(2), 2)
  }
  test("climbStairs 3 Stufen") {
    assertEquals(climbStairs(3), 3)
  }
  test("climbStairs 5 Stufen") {
    assertEquals(climbStairs(5), 8)
  }
  test("climbStairs 10 Stufen") {
    assertEquals(climbStairs(10), 89)
  }
  test("climbStairs 45 Stufen (grösster Wert bei LeetCode, muss sofort fertig sein)") {
    assertEquals(climbStairs(45), 1836311903)
  }

  val sortiert = Array(-1, 0, 3, 5, 9, 12)

  test("search Beispiel 1 von LeetCode") {
    assertEquals(search(sortiert, 9), 4)
  }
  test("search Beispiel 2 von LeetCode, nicht vorhanden") {
    assertEquals(search(sortiert, 2), -1)
  }
  test("search erstes Element") {
    assertEquals(search(sortiert, -1), 0)
  }
  test("search letztes Element") {
    assertEquals(search(sortiert, 12), 5)
  }
  test("search kleiner als alle Elemente") {
    assertEquals(search(sortiert, -5), -1)
  }
  test("search grösser als alle Elemente") {
    assertEquals(search(sortiert, 20), -1)
  }
  test("search findet jedes Element an seinem Index") {
    for i <- sortiert.indices do assertEquals(search(sortiert, sortiert(i)), i)
  }
  test("search ein Element, vorhanden") {
    assertEquals(search(Array(5), 5), 0)
  }
  test("search ein Element, nicht vorhanden") {
    assertEquals(search(Array(5), 7), -1)
  }
  test("search leeres Array") {
    assertEquals(search(Array[Int](), 3), -1)
  }

  // LeetCode erlaubt jede Reihenfolge, deshalb wird als Menge verglichen.
  test("permute ein Element") {
    assertEquals(permute(Array(1)), List(List(1)))
  }
  test("permute zwei Elemente") {
    assertEquals(permute(Array(0, 1)).toSet, Set(List(0, 1), List(1, 0)))
  }
  test("permute drei Elemente") {
    assertEquals(
      permute(Array(1, 2, 3)).toSet,
      Set(
        List(1, 2, 3),
        List(1, 3, 2),
        List(2, 1, 3),
        List(2, 3, 1),
        List(3, 1, 2),
        List(3, 2, 1)
      )
    )
  }
  test("permute drei Elemente, keine Anordnung doppelt") {
    assertEquals(permute(Array(1, 2, 3)).length, 6)
  }
  test("permute vier Elemente ergibt 24 verschiedene Anordnungen") {
    val alle = permute(Array(1, 2, 3, 4))
    assertEquals(alle.length, 24)
    assertEquals(alle.toSet.size, 24)
    for p <- alle do assertEquals(p.sorted, List(1, 2, 3, 4))
  }
}

class Teil7Tests extends munit.FunSuite with OffeneUeberspringen {
  test("product leere Liste") {
    assertEquals(product(Nil), 1)
  }
  test("product ein Element") {
    assertEquals(product(List(5)), 5)
  }
  test("product Beispiel") {
    assertEquals(product(List(2, 3, 4)), 24)
  }
  test("product mit 0") {
    assertEquals(product(List(2, 0, 4)), 0)
  }
  test("product mit negativer Zahl") {
    assertEquals(product(List(-2, 3)), -6)
  }

  test("productTail leere Liste") {
    assertEquals(productTail(Nil), 1)
  }
  test("productTail ein Element") {
    assertEquals(productTail(List(5)), 5)
  }
  test("productTail Beispiel") {
    assertEquals(productTail(List(2, 3, 4)), 24)
  }
  test("productTail mit 0") {
    assertEquals(productTail(List(2, 0, 4)), 0)
  }
  test("productTail mit negativer Zahl") {
    assertEquals(productTail(List(-2, 3)), -6)
  }
  test("productTail eine Million Einsen ohne StackOverflow") {
    assertEquals(productTail(List.fill(1000000)(1)), 1)
  }

  test("productFold leere Liste") {
    assertEquals(productFold(Nil), 1)
  }
  test("productFold ein Element") {
    assertEquals(productFold(List(5)), 5)
  }
  test("productFold Beispiel") {
    assertEquals(productFold(List(2, 3, 4)), 24)
  }
  test("productFold mit 0") {
    assertEquals(productFold(List(2, 0, 4)), 0)
  }
  test("productFold mit negativer Zahl") {
    assertEquals(productFold(List(-2, 3)), -6)
  }

  test("alle drei Varianten liefern dasselbe") {
    val xs = List(3, -2, 7, 1, 5)
    assertEquals(productTail(xs), product(xs))
    assertEquals(productFold(xs), product(xs))
  }
}
