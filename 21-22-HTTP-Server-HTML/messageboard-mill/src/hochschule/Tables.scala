// Programming I — Lecture 20: Databases
// Relational model: one case class per table for ScalaSql, and the CREATE TABLE statements.
// Reconstruction of the missing v20-db starting point for the Hochschule example – see REKONSTRUKTION.md

package hochschule

import scalasql.*

// Names are mapped by ScalaSql: ProgramRow -> program_row, programId -> program_id

// --- slide: Tables as Case Classes

case class ProgramRow[T[_]](id: T[Int], name: T[String], title: T[String])
object ProgramRow extends Table[ProgramRow]

case class CourseRow[T[_]](
    id: T[Int],
    programId: T[Int],
    semester: T[String],
    title: T[String],
    professor: T[String],
    ects: T[Int]
)
object CourseRow extends Table[CourseRow]

// --- reconstructed: not on a slide; columns from slide "SQL: Creating Tables"

case class StudentRow[T[_]](courseId: T[Int], studentId: T[Int], name: T[String], program: T[String])
object StudentRow extends Table[StudentRow]

case class RoomRow[T[_]](courseId: T[Int], idx: T[Int], name: T[String], seats: T[Int])
object RoomRow extends Table[RoomRow]

// --- statements from slide "SQL: Creating Tables"; object Schema as in saillog@v20-db

object Schema:
  val ddl = List(
    "CREATE TABLE IF NOT EXISTS program_row (id INTEGER PRIMARY KEY, name TEXT, title TEXT)",
    "CREATE TABLE IF NOT EXISTS course_row (id INTEGER PRIMARY KEY, program_id INTEGER, " +
      "semester TEXT, title TEXT, professor TEXT, ects INTEGER)",
    "CREATE TABLE IF NOT EXISTS student_row (course_id INTEGER, student_id INTEGER, " +
      "name TEXT, program TEXT)",
    "CREATE TABLE IF NOT EXISTS room_row (course_id INTEGER, idx INTEGER, " +
      "name TEXT, seats INTEGER)"
  )
