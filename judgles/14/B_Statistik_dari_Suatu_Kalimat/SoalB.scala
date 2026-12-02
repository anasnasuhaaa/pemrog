import scala.io.StdIn.readLine

class StatistikKalimat {
  def hitung(kalimat: String): (Int, Int, Int, Int) = {
    val teks = kalimat.toLowerCase

    val kata = teks.split("[^a-z]+").filter(_.nonEmpty)
    val huruf = teks.filter(c => c >= 'a' && c <= 'z')
    val vokal = huruf.count(c => "aiueo".contains(c))
    val konsonan = huruf.length - vokal

    (kata.length, huruf.length, vokal, konsonan)
  }
}

object SoalB {
  def main(args: Array[String]): Unit = {
    val kalimat = readLine()
    val statistik = new StatistikKalimat()

    val (kata, huruf, vokal, konsonan) = statistik.hitung(kalimat)

    println(s"$kata $huruf $vokal $konsonan")
  }
}
