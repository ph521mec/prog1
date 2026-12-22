// Programming I — Lecture 20: Databases
// Relational store: SQLite via ScalaSql, behind the same repository trait.
// Reconstruction of the missing v20-db starting point for the Hochschule example – see REKONSTRUKTION.md

package hochschule

import scalasql.*, scalasql.SqliteDialect.*

// --- slide: Connecting

class SqlRepository(url: String) extends HochschuleRepository:
  private val ds = org.sqlite.SQLiteDataSource()
  ds.setUrl(url)
  private val client = DbClient.DataSource(ds, config = new Config {})
  client.transaction(db => Schema.ddl.foreach(db.updateRaw(_)))

  // --- slide: Select

  def programs: List[Program] = client.transaction { db =>
    db.run(ProgramRow.select).map(r => Program(r.id, r.name, r.title)).toList
  }

  // --- slide: Insert

  def addProgram(p: Program): Unit = client.transaction { db =>
    db.run(ProgramRow.insert.columns(_.id := p.id, _.name := p.name, _.title := p.title))
  }

  // --- slide: Reading a Course with Its Lists

  def courses: List[Course] = client.transaction { db =>
    val studentsByCourse = db.run(StudentRow.select).groupBy(_.courseId)

    db.run(CourseRow.select.sortBy(_.id))
      .map { r =>
        val students = studentsByCourse.getOrElse(r.id, Nil)
        val rooms    = db
          .run(RoomRow.select.filter(_.courseId === r.id).sortBy(_.idx))
          .map(rm => Room(rm.name, rm.seats))
        Course(
          r.id,
          r.programId,
          r.semester,
          r.title,
          r.professor,
          r.ects,
          students.map(s => Student(s.studentId, s.name, s.program)).toList,
          rooms.toList
        )
      }
      .toList
  }

  // --- reconstructed: not on a slide; same pattern as addTrip in saillog@v20-db

  def addCourse(c: Course): Unit = client.transaction { db =>
    db.run(
      CourseRow.insert.columns(
        _.id        := c.id,
        _.programId := c.programId,
        _.semester  := c.semester,
        _.title     := c.title,
        _.professor := c.professor,
        _.ects      := c.ects
      )
    )
    for s <- c.students do
      db.run(
        StudentRow.insert
          .columns(_.courseId := c.id, _.studentId := s.studentId, _.name := s.name, _.program := s.program)
      )
    for (r, i) <- c.rooms.zipWithIndex do
      db.run(RoomRow.insert.columns(_.courseId := c.id, _.idx := i, _.name := r.name, _.seats := r.seats))
  }

  // --- slide: Join and Group By

  override def ectsPerProgram: Map[String, Int] = client.transaction { db =>
    db.run(
      CourseRow.select
        .join(ProgramRow)(_.programId === _.id)
        .groupBy { case (_, program) => program.name } { rows => rows.sumBy(_._1.ects) }
    ).toMap
  }

  override def ectsPerSemester: Map[String, Int] = client.transaction { db =>
    db.run(
      CourseRow.select
        .groupBy { course => course.semester } { rows => rows.sumBy(_.ects) }
    ).toMap
  }

  override def coursesOfProgram(programId: Int): List[Course] = client.transaction { db =>
    db.run(
      CourseRow.select
        .filter(_.programId === programId)
        .sortBy(_.id)
    ).map { r =>
      val students = db
        .run(StudentRow.select.filter(_.courseId === r.id))
        .map(s => Student(s.studentId, s.name, s.program))
      val rooms = db
        .run(RoomRow.select.filter(_.courseId === r.id).sortBy(_.idx))
        .map(rm => Room(rm.name, rm.seats))
      Course(r.id, r.programId, r.semester, r.title, r.professor, r.ects, students.toList, rooms.toList)
    }.toList
  }
