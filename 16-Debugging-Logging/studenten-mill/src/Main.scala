import scala.util.Try
import scala.util.Using
import scala.io.Source
import scala.util.Success
import scala.util.Failure
import Console.RED
import Console.GREEN
import Console.YELLOW
import Console.RESET
import com.typesafe.scalalogging.LazyLogging

@main def main(): Unit =
  StudentenImport.lesenUndAuswerten("students.csv")

object StudentenImport extends LazyLogging:

  def lesenUndAuswerten(path: String): Unit =
    StudentenImport.readConfig(path) match
      case Failure(e) =>
        logger.error(s"${RED}Datei nicht lesbar:${RESET} ${e.getMessage}")
      case Success(lines) => StudentenImport.auswerten(lines)

  def auswerten(lines: List[String]): Unit =
    val parsed = lines.map(parseLine)
    parsed.foreach(line => logger.debug(s"Geparsed: ${line}"))

    val fehler = parsed.collect { case Failure(e) => e.getMessage() }
    val inputs = parsed.collect { case Success(in) => in }

    val ergebnisse = inputs.map(in => in -> StudentInput.toStudent(in))
    val invalids   = ergebnisse.collect { case (in, None) => in }
    val studenten  = ergebnisse.collect { case (_, Some(s)) => s }

    println("Fehlerhafte Zeilen:")
    fehler.foreach(err => logger.error(s"${RED}Fehlerhafte Zeile:${RESET} ${err}"))
    println("\nInvalide Eingaben:")
    invalids.foreach(in => logger.warn(s"${YELLOW}Ungültige Eingabe:${RESET} ${in}"))
    println("\nValide Studenten:")
    studenten.foreach(stud => logger.info(s"${GREEN}Gültiger Student:${RESET} ${stud}"))

  def readConfig(path: String): Try[List[String]] =
    Using(Source.fromFile(path))(_.getLines().toList)

  def parseLine(line: String): Try[StudentInput] =
    val split = line.split(",")
    if split.length == 3 then Success(StudentInput(split(0), split(1), split(2)))
    else
      val n = if split.length == 1 then " " else "n"
      Failure(new IllegalArgumentException(s"Erwartet 3 Felder. gefunden wurde${n} ${split.length}: \"${line}\" "))
