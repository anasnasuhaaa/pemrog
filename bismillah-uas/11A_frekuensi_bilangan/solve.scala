import scala.io.StdIn
object solve {
  def main(args: Array[String]): Unit = {
    val n = StdIn.readInt()
    val data = StdIn.readLine().trim.split("\\s+").map(_.toInt).toList

    data
      .groupBy(identity)
      .mapValues(_.size)
      .toList
      .sortBy(_._1)
      .foreach({ case (k, v) =>
        println(s"$k -> $v")
      })
  }
}
