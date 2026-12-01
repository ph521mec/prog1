import scala.io.Source
import scala.util.Using
import scala.util.Try
import sttp.client4.*
import sttp.model.Header
import scala.compiletime.ops.double
import org.json4s.native.*
import org.json4s.JsonMethods
import org.json4s.*

implicit val formats: Formats = DefaultFormats

var requests = 0
case class IssReading(time: Long, lat: Double, lon: Double, altitude: Double, velocity: Double)

@main def main(): Unit =
  val iss: LazyList[IssReading] = LazyList.continually(counted("https://api.wheretheiss.at/v1/satellites/25544"))
  // val snapshot                  = iss.take(3).toList
  // snapshot.foreach(x => println(fetchAddress(x.lat.toString(), x.lon.toString())))

def counted(url: String): IssReading =
  Thread.sleep(1000)
  requests += 1
  fetch(url)

def fetch(url: String): IssReading =
  val json = Source.fromURL(url).mkString
  IssReading(
    field(json, "timestamp").toLong,
    field(json, "latitude"),
    field(json, "longitude"),
    field(json, "altitude"),
    field(json, "velocity")
  )

def fetchAddress(lat: String, lon: String): String =
  val req = quickRequest
    .get(uri"https://nominatim.openstreetmap.org/reverse?lat=${lat}&lon=${lon}&format=json")
    .headers(Header("User-Agent", "PT1/1.0"))

  val result = req.send(DefaultSyncBackend())
  val body   = result.body
  val json   = parseJson(body)
  (json \ "display_name").extractOrElse("a")

def field(json: String, name: String): Double = // minimal JSON parsing
  raw""""$name":(-?[\d.]+)""".r.findFirstMatchIn(json).get.group(1).toDouble
