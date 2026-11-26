// Gibt zu jeder Teilaufgabe ein Beispiel aus. Start: ./mill run
// Bricht beim ersten ??? ab, das noch nicht ersetzt ist.
@main def main() =
  println(s"1   digitSum(1234)                = ${digitSum(1234)}")
  println(s"2   max(List(3, 9, 4))            = ${max(List(3, 9, 4))}")
  println(s"3a  power(2.0, 10)                = ${power(2.0, 10)}")
  println(s"3b  sumTo(100)                    = ${sumTo(100)}")
  println(s"4a  sumToTail(100)                = ${sumToTail(100)}")
  println(s"4b  lengthTail(List(7, 8, 9))     = ${lengthTail(List(7, 8, 9))}")
  println(s"5a  isPalindrome(\"anna\")          = ${isPalindrome("anna")}")
  println(s"5b  flatten(List(List(1, 2), List(3))) = ${flatten(List(List(1, 2), List(3)))}")
  println(s"6a  myPow(2.0, -2)                = ${myPow(2.0, -2)}")
  println(s"6b  climbStairs(5)                = ${climbStairs(5)}")
  println(s"6c  search(Array(1, 4, 7, 9), 7)  = ${search(Array(1, 4, 7, 9), 7)}")
  println(s"6d  permute(Array(1, 2, 3))       = ${permute(Array(1, 2, 3))}")
  println(s"7   product(List(2, 3, 4))        = ${product(List(2, 3, 4))}")
  println(s"7   productTail(List(2, 3, 4))    = ${productTail(List(2, 3, 4))}")
  println(s"7   productFold(List(2, 3, 4))    = ${productFold(List(2, 3, 4))}")
