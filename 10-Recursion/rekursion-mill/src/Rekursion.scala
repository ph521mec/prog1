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
def myPow(x: Double, n: Int): Double =
  def myPowInner(x: Double, n: Long): Double =
    if (n < 0) 1 / myPowInner(x, -n)
    else if (n == 0) 1
    else if (n % 2 == 0)
      val myPowHalved = myPowInner(x, n / 2)
      myPowHalved * myPowHalved
    else myPowInner(x, n - 1) * x
  myPowInner(x, n)

// ---- 6b ---- LeetCode 70
def climbStairs(n: Int): Int =
  @tailrec
  def climbStairsInner(n: Int, accnm2: Int, accnm1: Int): Int =
    if (n == 1) then accnm2
    else if (n == 2) then accnm1
    else if (n > 2) then climbStairsInner(n - 1, accnm1, accnm2 + accnm1)
    else throw new IllegalArgumentException("nicht für n < 1 definiert")
  climbStairsInner(n, 1, 2)

// ---- 6c ---- LeetCode 704
def search(nums: Array[Int], target: Int): Int =
  @tailrec
  def searchInner(lo: Int, hi: Int): Int =
    val mid = (lo + hi) / 2
    if (lo > hi) -1
    else if (nums(mid) == target) mid
    else if (nums(mid) > target) searchInner(lo, mid - 1)
    else searchInner(mid + 1, hi)
  searchInner(0, nums.length - 1)

// ---- 6d ---- LeetCode 46
def permute(nums: Array[Int]): List[List[Int]] =
  val xs = nums.toList
  def permuteInner(xs: List[Int]): List[List[Int]] =
    xs match
      case h :: Nil => List(h :: Nil)
      case _ :: _   =>
        for
          x <- xs
          p <- permuteInner(xs.patch(xs.indexOf(x), Nil, 1))
        yield x :: p
      case Nil => throw new IllegalArgumentException("nicht auf der leeren Liste definiert")
  permuteInner(xs)

// ---- 7 ---- product auf drei Arten

// rekursiv mit match
def product(xs: List[Int]): Int =
  xs match
    case Nil    => 1
    case h :: t => product(t) * h

// endrekursiv mit @tailrec und Akkumulator
def productTail(xs: List[Int]): Int =
  @tailrec
  def productTailInner(xs: List[Int], acc: Int): Int =
    xs match
      case Nil    => acc
      case h :: t => productTailInner(t, acc * h)
  productTailInner(xs, 1)

// mit foldLeft
def productFold(xs: List[Int]): Int = xs.foldLeft(1)(_ * _)
