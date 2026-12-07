object Soal1{
    import scala.io.StdIn.readLine
    def main(args: Array[String]) : Unit = {
        val input = readLine().trim.split("\\s+").map(_.toInt).toList

        val n = input(0)
        val a = input(1)
        val b = input(2)

        val data = readLine().trim.split("\\s+").map(_.toInt).toList
        val result = data.filter(x => x % a == 0 || x % b == 0).map(_*2).sum

        println(result)
    }
}