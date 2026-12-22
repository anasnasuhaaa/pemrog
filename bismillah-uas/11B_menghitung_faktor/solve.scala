import scala.io.StdIn
object solve {
  def main(args: Array[String]): Unit = {
    StdIn.readInt()
    val data = StdIn.readLine().trim.split("\\s+").map(_.toInt).toList
    val hasil = data.sorted
      .map(n => (n, (1 to n).count(x => n % x == 0)))
    hasil.foreach({ case (k, v) =>
      println(s"$k -> $v")
    })
  }
}
