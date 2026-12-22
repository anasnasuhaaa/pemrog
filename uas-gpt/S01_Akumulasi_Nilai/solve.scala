import scala.io.StdIn.readLine
object solve {
  def main(args: Array[String]): Unit = {
    val input_row_1 = readLine().trim.split("\\s+").map(_.toInt).toList
    val k = input_row_1(1)
    val data = readLine().trim.split("\\s+").map(_.toLong).toList

    val result =
      data.filter(x => x % 2 == 0 && x >= k).map(x => (x - k) * (x - k)).map(_.toLong)
    println(s"${result.size} ${result.sum}")

  }
}
