import scala.io.StdIn
object solve{
    def main(args:Array[String]): Unit = {
        val n = StdIn.readInt()

        val data1 = StdIn.readLine().trim.split("\\s+").map(_.toInt.abs).max
        val data2 = StdIn.readLine().trim.split("\\s+").map(_.toInt.abs).max

        val result = data1*data2
        println(result)
    }
}