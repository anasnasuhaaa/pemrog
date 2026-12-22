import scala.io.StdIn
object solve {
  class Transaksi(
      val nama_produk: String,
      jumlah_barang: Int,
      harga_satuan: Long
  ) {
    def hitungTotal(): Long = {
      val nilai_transaksi: Long = jumlah_barang * harga_satuan
      if (nilai_transaksi >= 100000) {
        (nilai_transaksi * 0.9).toLong
      } else {
        nilai_transaksi
      }
    }
  }

  def main(args: Array[String]): Unit = {
    val n = StdIn.readInt()
    val daftar: List[Transaksi] = List.fill(n) {
      val data = StdIn.readLine().trim.split("\\s+")
      new Transaksi(data(0), data(1).toInt, data(2).toLong)
    }
    daftar.foreach(x => println(s"${x.nama_produk} ${x.hitungTotal()}"))

    val result = daftar.map(x => x.hitungTotal()).sum
    println(result)
  }
}
