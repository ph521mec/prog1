// Programming I — Lecture 22: HTML
// The course file of Lecture 19: title, professor, ECTS and students – no id, program or semester yet.
// The slides of Lectures 21 and 22 call these `files.Course` and `files.Csv.parse`.
// Reconstruction of the missing starting point for the Hochschule example – see REKONSTRUKTION.md

package web

import upickle.default.*
import hochschule.Student

object files:

  case class Course(title: String, professor: String, ects: Int, students: List[Student]) derives ReadWriter

  // --- Lecture 19: CSV, one header and one row per student (parser from my task 19, accepts , and ;)

  object Csv:
    def parse(lines: Seq[String]): Course =
      val rows     = lines.drop(1).filter(_.nonEmpty).map(_.split("[,;]", -1)).toList
      val students = rows.map {
        case Array(_, _, _, id, name, program) => Student(id.trim.toInt, name.trim, program.trim)
        case other => throw IllegalArgumentException(s"expected 6 fields: ${other.mkString(",")}")
      }
      val first = rows.head
      Course(first(0).trim, first(1).trim, first(2).trim.toInt, students)
