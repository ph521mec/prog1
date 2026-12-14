// Programming I — Lecture 20: Databases
// Domain model of the Hochschule (Star Wars) example: programs, courses with students and rooms.
// Reconstruction of the missing v20-db starting point for the Hochschule example – see REKONSTRUKTION.md

package hochschule

import upickle.default.*

// --- Domain model (published Lecture20.scala: Lecture 19 data, extended with ids, semester and rooms)

case class Program(id: Int, name: String, title: String) derives ReadWriter

case class Student(studentId: Int, name: String, program: String) derives ReadWriter

case class Room(name: String, seats: Int) derives ReadWriter

case class Course(
    id: Int,
    programId: Int,
    semester: String,
    title: String,
    professor: String,
    ects: Int,
    students: List[Student],
    rooms: List[Room]
) derives ReadWriter
