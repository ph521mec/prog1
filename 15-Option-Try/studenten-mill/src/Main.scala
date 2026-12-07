import scala.util.Try
import scala.util.Using
import scala.io.Source
import scala.util.Success
import scala.util.Failure
import Console.RED
import Console.RESET
import java.io.File

@main def main(): Unit =
  readConfig("students.csv") match
    case Failure(e)     => println(s"${RED}Datei nicht lesbar:${RESET} ${e.getMessage}")
    case Success(lines) => auswerten(lines)

def auswerten(lines: List[String]): Unit =
  val parsed = lines.map(parseLine)

  val fehler = parsed.collect { case Failure(e) => e.getMessage() }
  val inputs = parsed.collect { case Success(in) => in }

  val ergebnisse = inputs.map(in => in -> StudentInput.toStudent(in))
  val invalids   = ergebnisse.collect { case (in, None) => in }
  val studenten  = ergebnisse.collect { case (_, Some(s)) => s }

  println("Fehlerhafte Zeilen:")
  fehler.foreach(println)
  println("\nInvalide Eingaben:")
  invalids.foreach(println)
  println("\nValide Studenten:")
  studenten.foreach(println)

def readConfig(path: String): Try[List[String]] =
  Using(Source.fromFile(path))(_.getLines().toList)

def parseLine(line: String): Try[StudentInput] =
  val split = line.split(",")
  if split.length == 3 then Success(StudentInput(split(0), split(1), split(2)))
  else
    val n = if split.length == 1 then " " else "n"
    Failure(new IllegalArgumentException(s"Erwartet 3 Felder. gefunden wurde${n} ${split.length}: \"${line}\" "))
