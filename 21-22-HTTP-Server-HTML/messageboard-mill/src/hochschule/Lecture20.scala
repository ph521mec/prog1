// Programming I — Lecture 20: Databases
// Running example: the Hochschule (Star Wars) — programs, courses with students, stored behind one repository trait.
// Two storages: a JSON file (document store) and SQLite with ScalaSql (relational).
// Run with: ./mill run     (writes hochschule.json and hochschule.db in this folder)
//           ./mill runMain hochschule.showSql
// Reconstruction of the missing v20-db starting point for the Hochschule example – see REKONSTRUKTION.md

package hochschule

// --- Sample data (published Lecture20.scala): Lightsaber 101 (AIN) and Mathematik I (KIB), Yoda as professor

object SampleData:
  val ain = Program(1, "AIN", "Applied Computer Science")
  val kib = Program(2, "KIB", "Applied Artificial Intelligence")

  val luke   = Student(12345, "Luke Skywalker", "AIN")
  val mace   = Student(23456, "Mace Windu", "AIN")
  val obiwan = Student(34567, "Obi-Wan Kenobi", "KIB")
  val quigon = Student(45678, "Qui-Gon Jinn", "KIB")

  val lightsaber101 = Course(1, ain.id, "2026-WS", "Lightsaber 101", "Yoda", 6, List(luke, mace), Nil)
  val mathematik1   = Course(2, kib.id, "2026-WS", "Mathematik I", "Yoda", 6, List(obiwan, quigon), Nil)

  def fill(repo: HochschuleRepository, data: os.Path): Unit =
    if repo.programs.isEmpty then
      repo.addProgram(ain)
      repo.addProgram(kib)
    if repo.courses.isEmpty then
      repo.addCourse(lightsaber101)
      repo.addCourse(mathematik1)

// --- One report for every storage (slide: Using the Trait)

def report(repo: HochschuleRepository): Unit =
  println(s"  programs: ${repo.programs.map(_.name)}")
  println(s"  courses: ${repo.courses.map(c => s"${c.id} ${c.title} (${c.students.size} students)")}")
  println(s"  ects per program: ${repo.ectsPerProgram}")
  println(s"  ects per semester: ${repo.ectsPerSemester}")
  println(s"  course 2 students: ${repo.course(2).map(_.students.map(_.name))}")
  println(s"  program 1 courses: ${repo.coursesOfProgram(1).map(_.title)}")
  println(s"  program 2 courses: ${repo.coursesOfProgram(2).map(_.title)}")

// --- published Lecture20.scala; removing hochschule.db as well follows saillog@v20-db

@main def lecture20(): Unit =
  val data     = os.pwd / "data"
  val jsonFile = os.pwd / "hochschule.json"
  os.remove(jsonFile) // start with an empty Hochschule on every run
  os.remove(os.pwd / "hochschule.db")
  val repos = List("JSON file" -> JsonFileRepository(jsonFile), "SQLite" -> SqlRepository("jdbc:sqlite:hochschule.db"))
  for (name, repo) <- repos do
    SampleData.fill(repo, data)
    println(name)
    report(repo)
  println(s"same courses in both: ${repos(0)._2.courses == repos(1)._2.courses}")
  println(s"course 99: ${repos(0)._2.course(99)}")
  println(s"next course id: ${repos(0)._2.nextCourseId}")
// --- slide: The Generated SQL; main as in saillog@v20-db

@main def showSql(): Unit =
  import scalasql.*, scalasql.SqliteDialect.*
  val ds     = org.sqlite.SQLiteDataSource(); ds.setUrl("jdbc:sqlite::memory:")
  val client = DbClient.DataSource(ds, config = new Config {})
  client.transaction { db =>
    println(
      db.renderSql(
        CourseRow.select
          .join(ProgramRow)(_.programId === _.id)
          .groupBy { case (_, program) => program.name } { rows => rows.sumBy(_._1.ects) }
      )
    )
    println(
      db.renderSql(
        CourseRow.select
          .groupBy { course => course.semester } { rows => rows.sumBy(_.ects) }
      )
    )
    (1 to 2).foreach(i =>
      println(
        db.renderSql(
          CourseRow.select
            .filter(_.programId === i)
            .sortBy(_.id)
        )
      )
    )
  }
