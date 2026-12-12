import scala.io.StdIn
object solve{
    def main(args:Array[String]): Unit = {
        val n = StdIn.readLong()
        val data = StdIn.readLine().trim.split("\\s+").map(_.toLong).toList
        val result = data.map(x => x*x).filter(x => x %2 == 0).sum
        println(result)
    }
}