import scala.io.StdIn.readLine

case class Transaksi(
    id: String,
    namaProduk: String,
    jumlah: Int,
    hargaSatuan: Double,
    kategori: String
)

object Penjualan {
    def hitungTotal(daftar: List[Transaksi]): Double = {
        daftar.map(x => x.jumlah * x.hargaSatuan).sum
    }

    def filterKategori(daftar: List[Transaksi], kat: String): List[Transaksi] = {
        daftar.filter(x => x.kategori == kat)
    }

    def beriDiskonElektronik(daftar: List[Transaksi]): List[Transaksi] = {
        daftar.map(x =>
            if (x.kategori == "Elektronik")
                x.copy(hargaSatuan = x.hargaSatuan * 0.9)
            else
                x
        )
    }
}

object Main {
    def main(args: Array[String]): Unit = {
        val n = readLine().trim.toInt

        val daftar = List.fill(n) {
            val input = readLine().trim.split("\\s+")
            Transaksi(
                input(0),
                input(1),
                input(2).toInt,
                input(3).toDouble,
                input(4)
            )
        }

        val diskon = Penjualan.beriDiskonElektronik(daftar)
        val result = Penjualan.hitungTotal(diskon)

        println(f"$result%.2f")
    }
}