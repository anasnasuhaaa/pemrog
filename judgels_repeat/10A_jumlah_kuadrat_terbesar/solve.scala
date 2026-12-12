import scala.io.StdIn.readLine
object solve {
  def main(args: Array[String]): Unit = {
    val row1_input = readLine().trim.split("\\s+").map(_.toInt).toList
    val data = readLine().trim
      .split("\\s+")
      .map(_.toLong)
      .toList
      .filter(x => x >= 0 && x % 2 == 0)
      .sortWith(_ > _)
      .map(x => x * x)
      .take(row1_input(1))

    var total: Long = 0
    data.foreach(x => total += x)
    println(total)
  }
}
