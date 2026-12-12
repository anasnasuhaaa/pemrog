import scala.io.StdIn.readInt
object solve {

  def fac(n: Int): Int = {
    var result = 1;
    for (i <- 1 to n) result *= i
    return result
  }

  def main(args: Array[String]): Unit = {
    val n = readInt()
    println(fac(n))
  }
}
