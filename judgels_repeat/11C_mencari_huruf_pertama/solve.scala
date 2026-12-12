import scala.io.StdIn
object solve {
  def main(args: Array[String]): Unit = {
    val input = StdIn.readLine().trim.split("\\s+").toList
    val target = input(1)

    var result = 0
    for (i <- 0 to input(0).toInt - 1) {
      val input = StdIn.readLine().toLowerCase()
      if (input.contains(target)) {
        result = result + 1
      }
    }
    
    println(result)
  }
}
