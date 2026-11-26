import scala.annotation.tailrec

// Aufgabe 10: Rekursion
//
// Die Rekurrenzgleichungen stehen in ../Rekurrenzgleichungen.pdf.
// Die Nummern hier (1, 2, 3a, ...) sind dieselben wie dort.
//
// Jedes ??? durch den Code ersetzen, dann den Test dazu laufen lassen:
//   ./mill test.testOnly Teil1Tests

// ---- 1 ----
def digitSum(n: Int): Int = ???

// ---- 2 ---- mit Pattern Matching
def max(xs: List[Int]): Int = ???

// ---- 3a ----
def power(x: Double, n: Int): Double = ???

// ---- 3b ----
def sumTo(n: Int): Int = ???

// ---- 4a ---- endrekursiv mit @tailrec
def sumToTail(n: Int): Int = ???

// ---- 4b ---- endrekursiv mit @tailrec
def lengthTail[A](xs: List[A]): Int = ???

// ---- 5a ----
def isPalindrome(s: String): Boolean = ???

// ---- 5b ----
def flatten(xs: List[List[Int]]): List[Int] = ???

// ---- 6a ---- LeetCode 50
def myPow(x: Double, n: Int): Double = ???

// ---- 6b ---- LeetCode 70
def climbStairs(n: Int): Int = ???

// ---- 6c ---- LeetCode 704
def search(nums: Array[Int], target: Int): Int = ???

// ---- 6d ---- LeetCode 46
def permute(nums: Array[Int]): List[List[Int]] = ???

// ---- 7 ---- product auf drei Arten

// rekursiv mit match
def product(xs: List[Int]): Int = ???

// endrekursiv mit @tailrec und Akkumulator
def productTail(xs: List[Int]): Int = ???

// mit foldLeft
def productFold(xs: List[Int]): Int = ???
