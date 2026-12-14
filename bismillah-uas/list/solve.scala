import scala.collection.mutable
object solve {
  def main(args: Array[String]): Unit = {
    case class Data(x: Int)
val a = List(Data(3), Data(5))
val b = a.map(p => p.copy(x = p.x * 2))
println(a.last.x + b.head.x)
  }
}
