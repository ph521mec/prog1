// Programming I — Lecture 22: HTML
// The HTML routes of the Hochschule. They run in the same server as the JSON routes of task 21 (see BoardServer).
// Reconstruction of the missing starting point for the Hochschule example – see REKONSTRUKTION.md

package web

import upickle.default.*
import hochschule.*
import board.BoardServer.repo
import board.BoardServer.messages

object HochschulePages extends cask.Routes:

  // --- slide: Serving HTML with Cask

  def html(content: String, status: Int = 200) =
    cask.Response(content, statusCode = status, headers = Seq("Content-Type" -> "text/html; charset=utf-8"))

  def programName(id: Int): String = repo.program(id).fold("?")(_.name)

  @cask.get("/")
  def index() = html(RawHtml.overview(repo.courses.map(c => (c, programName(c.programId)))))

  @cask.get("/programs")
  def programs() = html(
    RawHtml.programs(
      repo.programs.map(p =>
        (
          p,
          repo.courses.filter(_.programId == p.id).length,
          repo.courses.filter(_.programId == p.id).map(c => c.ects).sum
        )
      )
    )
  )

  // --- slide: The Route: 200 or 404

  @cask.get("/courses/:id")
  def coursePage(id: Int) = repo.course(id) match
    case Some(c) => html(RawHtml.detail(c, programName(c.programId), repo.courses))
    case None    => html(RawHtml.page("Not found", s"<p>No course $id</p>"), 404)

  // --- slide: The Select Box

  @cask.get("/courses/new")
  def newCourse() = html(RawHtml.form(repo.programs))

  @cask.get("/programs/new")
  def newProgram() = html(RawHtml.programForm())

  // --- slide: Receiving the Upload

  @cask.postForm("/courses")
  def createCourse(semester: String, programId: Int, file: cask.FormFile) =
    val path   = os.Path(file.filePath.get)
    val text   = os.read(path)
    val parsed =
      if file.fileName.endsWith(".csv") then files.Csv.parse(text.linesIterator.toSeq)
      else read[files.Course](text)
    val course =
      Course(repo.nextCourseId, programId, semester, parsed.title, parsed.professor, parsed.ects, parsed.students, Nil)
    repo.addCourse(course)
    cask.Redirect(s"/courses/${course.id}")

  @cask.postForm("/programs")
  def createProgram(name: String, title: String) =
    def naechsteId = repo.programs.map(_.id).maxOption.getOrElse(0) + 1
    repo.addProgram(Program(naechsteId, name, title))
    cask.Redirect(s"/programs")

  initialize()
