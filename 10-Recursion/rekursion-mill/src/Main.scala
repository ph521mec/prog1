// Gibt zu jeder Teilaufgabe ein Beispiel aus. Start: ./mill run
// Funktionen, die noch ein ??? sind, erscheinen als "(noch offen)".

// Gibt "text = wert" aus. Der Wert wird erst hier drin berechnet (wert: => Any),
// damit ein ??? abgefangen werden kann, statt das Programm zu beenden.
def zeige(text: String)(wert: => Any): Unit =
  val ergebnis =
    try wert.toString
    catch case _: NotImplementedError => "(noch offen)"
  println(s"$text = $ergebnis")

@main def main() =
  zeige("1   digitSum(1234)                    ")(digitSum(1234))
  zeige("2   max(List(3, 9, 4))                ")(max(List(3, 9, 4)))
  zeige("3a  power(2.0, 10)                    ")(power(2.0, 10))
  zeige("3b  sumTo(100)                        ")(sumTo(100))
  zeige("4a  sumToTail(100)                    ")(sumToTail(100))
  zeige("4b  lengthTail(List(7, 8, 9))         ")(lengthTail(List(7, 8, 9)))
  zeige("5a  isPalindrome(\"anna\")              ")(isPalindrome("anna"))
  zeige("5b  flatten(List(List(1, 2), List(3)))")(flatten(List(List(1, 2), List(3))))
  zeige("6a  myPow(2.0, -2)                    ")(myPow(2.0, -2))
  zeige("6b  climbStairs(5)                    ")(climbStairs(5))
  zeige("6c  search(Array(1, 4, 7, 9), 7)      ")(search(Array(1, 4, 7, 9), 7))
  zeige("6d  permute(Array(1, 2, 3))           ")(permute(Array(1, 2, 3)))
  zeige("7   product(List(2, 3, 4))            ")(product(List(2, 3, 4)))
  zeige("7   productTail(List(2, 3, 4))        ")(productTail(List(2, 3, 4)))
  zeige("7   productFold(List(2, 3, 4))        ")(productFold(List(2, 3, 4)))
