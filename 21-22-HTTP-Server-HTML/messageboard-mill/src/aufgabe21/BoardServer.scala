package board

import upickle.default.*
import java.time.LocalDateTime
import scala.util.Try
import scala.util.Failure
import scala.util.Success
import hochschule.HochschuleRepository
import hochschule.SampleData
import hochschule.SqlRepository

object BoardServer extends cask.MainRoutes:

  override def host = "0.0.0.0"
  override def port = 8080

  override def allRoutes = Seq(this, web.HochschulePages)

  val repo: HochschuleRepository = SqlRepository("jdbc:sqlite:hochschule.db")
  if repo.programs.isEmpty then SampleData.fill(repo, os.pwd / "data")

  var messages: List[Message] = List(
    Message(0, 1, 12345, "Guten Tag", "Heyo wie geht es euch", LocalDateTime.now().minusDays(3).toString()),
    Message(1, 2, 34567, "Hier ein Kurzes Follow up", "Heyo wie lief der Kurs heute?", LocalDateTime.now().toString())
  )

  def json[T: Writer](value: T, status: Int = 200) = cask.Response(writeJs(value), statusCode = status)
  def fehler(meldung: String, status: Int)         = json(ujson.Obj("error" -> meldung), status)

  def fehlerIn(post: MessagePost): Option[String] =
    if post.titel.isBlank() then Some("Der Titel darf nicht leer sein")
    else if post.inhalt.isBlank() then Some("Der Inhalt darf nicht leer sein")
    else if repo.course(post.kursId).isEmpty then Some("Der angegebene Kurs existiert nicht")
    else None

  def liesPost(text: String): Try[MessagePost] =
    Try(read[MessagePost](text)) match
      case Failure(exception) => Failure(Exception(Option(exception.getCause).getOrElse(exception).getMessage))
      case Success(post)      =>
        fehlerIn(post) match
          case Some(meldung) => Failure(Exception(meldung))
          case None          => Success(post)

  def naechsteId: Int = messages.map(_.id).maxOption.getOrElse(0) + 1

  def nachricht(id: Int, post: MessagePost): Message =
    Message(id, post.kursId, post.autorMatrikel, post.titel, post.inhalt, LocalDateTime.now().toString())

  @cask.get("/api/messages")
  def msgs() = json(messages)

  @cask.get("/api/messages/:id")
  def msgs(id: Int) = messages.find(m => m.id == id) match
    case Some(m) => json(m)
    case None    => fehler(s"no message with id: $id", 404)

  @cask.post("/api/messages")
  def send(request: cask.Request) =
    liesPost(request.text()) match
      case Failure(grund) => fehler(grund.getMessage, 400)
      case Success(post)  =>
        val msg = nachricht(naechsteId, post)
        messages = messages :+ msg
        json(msg, 201)

  @cask.put("/api/messages/:id")
  def edit(id: Int, request: cask.Request) =
    messages.find(m => m.id == id) match
      case None    => fehler(s"no message with id: $id", 404)
      case Some(_) =>
        liesPost(request.text()) match
          case Failure(grund) => fehler(grund.getMessage, 400)
          case Success(post)  =>
            val msg = nachricht(id, post)
            messages = messages.map(m => if m.id == id then msg else m)
            json(msg)

  initialize()
