// Programming I — Lecture 20: Databases
// The repository trait: domain operations, independent of where the data is stored.
// Reconstruction of the missing v20-db starting point for the Hochschule example – see REKONSTRUKTION.md

package hochschule

// --- slide: The Trait

trait HochschuleRepository:
  def programs: List[Program]
  def addProgram(program: Program): Unit
  def courses: List[Course]
  def addCourse(course: Course): Unit

  def course(id: Int): Option[Course]   = courses.find(_.id == id)
  def program(id: Int): Option[Program] = programs.find(_.id == id)
  def nextCourseId: Int                 = courses.map(_.id).maxOption.getOrElse(0) + 1

  def ectsPerProgram: Map[String, Int] =
    courses.groupMapReduce(c => program(c.programId).fold("?")(_.name))(_.ects)(_ + _)

  def ectsPerSemester: Map[String, Int] =
    courses.groupMapReduce(_.semester)(_.ects)(_ + _)

  def coursesOfProgram(programId: Int): List[Course] =
    courses.filter(_.programId == programId)
