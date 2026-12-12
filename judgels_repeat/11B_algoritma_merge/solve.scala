import scala.io.StdIn.readLine
object solve{
    def main(args:Array[String]) : Unit = {
        var data1 = readLine().trim.split("\\s+").map(_.toInt).toArray
        var data2 = readLine().trim.split("\\s+").map(_.toInt).toArray

        val gabungan = data1.concat(data2).sorted

        println(gabungan.mkString(" "))
    }
}