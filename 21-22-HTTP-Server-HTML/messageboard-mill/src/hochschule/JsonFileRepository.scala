// Programming I — Lecture 20: Databases
// Document store: the whole Hochschule as one JSON file (os-lib and uPickle from Lecture 19).
// Reconstruction of the missing v20-db starting point for the Hochschule example – see REKONSTRUKTION.md

package hochschule

import upickle.default.*

// --- slide: Documents

case class Hochschule(programs: List[Program], courses: List[Course]) derives ReadWriter

// --- slide: JsonFileRepository

class JsonFileRepository(file: os.Path) extends HochschuleRepository:
  private def load: Hochschule =
    if os.exists(file) then read[Hochschule](os.read(file)) else Hochschule(Nil, Nil)
  private def save(hs: Hochschule): Unit = os.write.over(file, write(hs, indent = 2))

  def programs: List[Program]      = load.programs
  def courses: List[Course]        = load.courses
  def addProgram(p: Program): Unit = save(load.copy(programs = load.programs :+ p))
  def addCourse(c: Course): Unit   = save(load.copy(courses = load.courses :+ c))
