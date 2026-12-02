import scala.io.StdIn.readLine
import java.util.ArrayList
import scala.jdk.CollectionConverters.*

case class Transaksi(idProduk: Int, jumlahBarang: Int, hargaSatuan: Int) {
  def pendapatan: Long = jumlahBarang.toLong * hargaSatuan
}

class Penjualan {
  def hitung(
      transaksi: List[Transaksi],
      minJumlah: Int,
      batasPendapatan: Long
  ): Map[Int, Long] = {
    transaksi
      .filter(_.jumlahBarang >= minJumlah)
      .groupBy(_.idProduk)
      .map { case (id, data) =>
        id -> data.map(_.pendapatan).sum
      }
      .filter { case (_, total) =>
        total >= batasPendapatan
      }
  }
}

object SoalC {
  def main(args: Array[String]): Unit = {
    val Array(n, minJumlah, batasPendapatan) =
      readLine().trim.split("\\s+").map(_.toInt)

    val transaksi = new ArrayList[Transaksi]()

    (1 to n).foreach { _ =>
      val Array(id, jumlah, harga) =
        readLine().trim.split("\\s+").map(_.toInt)

      transaksi.add(Transaksi(id, jumlah, harga))
    }

    val penjualan = new Penjualan()

    val hasil = penjualan.hitung(
      transaksi.asScala.toList,
      minJumlah,
      batasPendapatan.toLong
    )

    println(hasil.size)

    hasil.toList.sortBy(_._1).foreach { case (id, total) =>
      println(s"$id $total")
    }
  }
}
