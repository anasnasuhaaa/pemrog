import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.ArrayList
import scala.jdk.CollectionConverters.*

class CustomerPoints {
  def updatePoints(
      customers: Map[Int, Int],
      transactions: List[(Int, Int)]
  ): (Map[Int, Int], Set[Int]) = {

    transactions.foldLeft((customers, Set.empty[Int])) {
      case ((points, ids), (id, change)) =>
        (points.updated(id, points(id) + change), ids + id)
    }
  }
}

object SoalA {
  def main(args: Array[String]): Unit = {
    val reader = new BufferedReader(new InputStreamReader(System.in))

    val Array(n, q) = reader.readLine().trim.split("\\s+").map(_.toInt)

    val customers = new ArrayList[(Int, Int)]()
    val transactions = new ArrayList[(Int, Int)]()

    (1 to n).foreach { _ =>
      val Array(id, points) =
        reader.readLine().trim.split("\\s+").map(_.toInt)

      customers.add((id, points))
    }

    (1 to q).foreach { _ =>
      val Array(id, change) =
        reader.readLine().trim.split("\\s+").map(_.toInt)

      transactions.add((id, change))
    }

    val customerPoints = new CustomerPoints()
    val (finalPoints, activeIds) = customerPoints.updatePoints(
      customers.asScala.toMap,
      transactions.asScala.toList
    )

    println(activeIds.size)
    activeIds.toList.sorted.foreach { id =>
      println(s"$id ${finalPoints(id)}")
    }
  }
}
