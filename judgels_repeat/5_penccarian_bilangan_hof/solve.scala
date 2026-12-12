import scala.io.StdIn.readLine
object solve {
  def main(args: Array[String]): Unit = {
    val read1 = readLine().trim.split("\\s+").map(_.toInt).toList
    val read2 = readLine().trim.split("\\s+").map(_.toInt).toList
    val target = read1(1)
    if (read2.contains(target)) println(1)
    else println(0)
  }
}
