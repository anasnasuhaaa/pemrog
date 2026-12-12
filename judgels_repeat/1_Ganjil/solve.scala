import scala.io.StdIn
object solve {
  def main(args: Array[String]): Unit = {
    val n = StdIn.readInt()
    val data = StdIn.readLine().trim.split("\\s+").map(_.toInt).toList

    var min = data(0)
    var max = data(0)

    for (n <- data) {
      if (n < min) min = n
      if (n > max) max = n
    }

    var total_ganjil = data.filter(x => x % 2 != 0).sum

    println(s"${min} ${max} ${total_ganjil}")
  }
}
