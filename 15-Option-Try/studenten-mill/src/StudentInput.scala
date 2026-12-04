import java.time.LocalDate

case class StudentInput(matrikel: String, email: String, enrolled: String):

  def validMatrikel: Option[Int] =
    if "[0-9]+".r.matches(matrikel) then matrikel.toIntOption else None

  def validEmail: Option[String] =
    if """.+@.+\..+""".r.matches(email) then Some(email) else None

  def validDate: Option[java.time.LocalDate] =
    try Some(LocalDate.parse(enrolled))
    catch case e: Exception => None

object StudentInput:
  def toStudent(in: StudentInput): Option[Student] =
    for
      matr <- in.validMatrikel
      mail <- in.validEmail
      enr  <- in.validDate
    yield Student(matr, mail, enr)
