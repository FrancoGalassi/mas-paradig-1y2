import scala.io.Source
import org.json4s._
import org.json4s.jackson.JsonMethods._

object FileIO {
  // Pure function to read subscriptions from a JSON file
  def readSubscriptions(): List[String] = {
    List(
      "http://localhost:8123/r/scala/.json",
      "http://localhost:8123/r/programming/.json"
    )
  }

  // Pure function to read subscriptions from a JSON file
  def readSubscriptionsFromFile(): List[Types.Subscription] = {
    val path = "../subscriptions.json"

    val b = Extraction.extract[Body](parse(body))
    println(b, url)


  }


  // Pure function to download JSON feed from a URL
  def downloadFeed(url: String): String = {
    val source = Source.fromURL(url)
    source.mkString
  }
}
