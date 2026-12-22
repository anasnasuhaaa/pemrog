error id: file://<WORKSPACE>/solve.scala:
file://<WORKSPACE>/solve.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -n.
	 -n#
	 -n().
	 -scala/Predef.n.
	 -scala/Predef.n#
	 -scala/Predef.n().
offset: 224
uri: file://<WORKSPACE>/solve.scala
text:
```scala
import scala.io.StdIn
object solve {
  def main(args: Array[String]): Unit = {
    StdIn.readInt()
    val data = StdIn.readLine().trim.split("\\s+").map(_.toInt).toList

    val hasil = data.sorted
      .map(n => (n, 1 <- @@n))
    println(hasil)
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 