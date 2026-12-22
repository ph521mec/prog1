package board

import upickle.default.*

case class Message(id: Int, kursId: Int, autorMatrikel: Int, titel: String, inhalt: String, datum: String)
    derives ReadWriter
case class MessagePost(kursId: Int, autorMatrikel: Int, titel: String, inhalt: String) derives ReadWriter
