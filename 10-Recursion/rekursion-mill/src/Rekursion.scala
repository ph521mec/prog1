import scala.annotation.tailrec

// Aufgabe 10: Rekursion
//
// Die Rekurrenzgleichungen stehen in ../Rekurrenzgleichungen.pdf.
// Die Nummern hier (1, 2, 3a, ...) sind dieselben wie dort.
//
// Jedes ??? durch den Code ersetzen, dann den Test dazu laufen lassen:
//   ./mill test.testOnly Teil1Tests

// ---- 1 ----
def digitSum(n: Int): Int =
  require(n >= 0)
  if (n < 10) n
  else (n % 10) + digitSum(n / 10)

// ---- 2 ---- mit Pattern Matching
def max(xs: List[Int]): Int =
  xs match
    case h :: Nil => h
    case h :: t   =>
      val tMax = max(t)
      if (h >= tMax) h
      else tMax
    case Nil => throw new IllegalArgumentException("max einer leeren Liste")

// ---- 3a ----
def power(x: Double, n: Int): Double =
  if (n == 0) 1
  else if (n > 0) power(x, n - 1) * x
  else throw new IllegalArgumentException("nicht für negative Potenzen definiert")

// ---- 3b ----
def sumTo(n: Int): Int =
  if (n == 0) 0
  else if (n > 0) sumTo(n - 1) + n
  else throw new IllegalArgumentException("nicht für negative n definiert")

// ---- 4a ---- endrekursiv mit @tailrec
def sumToTail(n: Int): Int =
  @tailrec
  def sumToInner(n: Int, acc: Int): Int =
    if (n == 0) acc
    else if (n > 0) sumToInner(n - 1, acc + n)
    else throw new IllegalArgumentException("nicht für negative n definiert")
  sumToInner(n, 0)

// ---- 4b ---- endrekursiv mit @tailrec
def lengthTail[A](xs: List[A]): Int =
  @tailrec
  def lengthTailInner(xs: List[A], acc: Int): Int =
    xs match
      case Nil    => acc
      case _ :: t => lengthTailInner(t, acc + 1)
  lengthTailInner(xs, 0)

// ---- 5a ----
def isPalindrome(s: String): Boolean =
  if (s.length() <= 1) true
  else if (s.head != s.last) false
  else isPalindrome(s.substring(1, s.length - 1))

// ---- 5b ----
def flatten(xs: List[List[Int]]): List[Int] =
  xs match
    case Nil    => Nil
    case h :: t => h ++ flatten(t)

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
