import scala.io.StdIn
object solve {
  def main(args: Array[String]): Unit = {
    val hurufMutu = List("A", "B", "C")
    var totalNilai = Array(0, 0, 0)

    val n = StdIn.readInt()
    val data = StdIn.readLine().trim.split("\\s+").map(_.toInt).toList

    for (i <- 0 to n - 1) {
      if (data(i) <= 100 && data(i) >= 85) totalNilai(0) += 1
      else if (data(i) >= 70) totalNilai(1) += 1
      else if (data(i) >= 60) totalNilai(2) += 1
    }

    val result = (hurufMutu zip totalNilai)
      .filter({ case (k, v) => v != 0 })
      .sortBy({ case (k, v) => (-v, k) })

    var isEmpty = true
    result.foreach(
      { case (k, v) =>
        if (v != 0) isEmpty = false
        println(s"$k $v")
      }
    )

    if (isEmpty) println("TIDAK ADA")
  }

}
