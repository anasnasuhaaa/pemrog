error id: file://<WORKSPACE>/solve.scala:
file://<WORKSPACE>/solve.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -t.
	 -t#
	 -t().
	 -scala/Predef.t.
	 -scala/Predef.t#
	 -scala/Predef.t().
offset: 159
uri: file://<WORKSPACE>/solve.scala
text:
```scala
object solve {
  def main(args: Array[String]): Unit = {
def f(L: List[Int]): List[Int] = L match {
    case a :: b :: t if a == b => f(b :: t)
    case h :: t@@ => h :: f(t)
    case Nil => Nil
}
println(f(List(1, 1, 2, 2, 1, 3)))
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 