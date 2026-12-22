object test {
  def main(args: Array[String]): Unit = {
    val data = List("aku", "dia", "kamu")
    val hasil = data.groupBy(_.length)
    print(hasil)
  }
}