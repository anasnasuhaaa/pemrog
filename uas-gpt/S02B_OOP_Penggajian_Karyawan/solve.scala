import scala.io.StdIn
object solve {
  abstract class Karyawan(val nama: String) {
    def hitungGaji: Long
  }
  class KaryawanTetap(
      override val nama: String,
      gaji_pokok: Long,
      tunjangan: Long
  ) extends Karyawan(nama) {
    override def hitungGaji = gaji_pokok + tunjangan

  }
  class KaryawanKontrak(
      override val nama: String,
      jumlah_jam_kerja: Int,
      upah_per_jam: Long
  ) extends Karyawan(nama) {
    override def hitungGaji: Long = jumlah_jam_kerja * upah_per_jam
  }

  def main(args: Array[String]): Unit = {
    val n = StdIn.readInt()

    val daftar: List[Karyawan] = List.fill(n) {
      val data = StdIn.readLine().trim.split("\\s+")
      if (data(0) == "T") {
        new KaryawanTetap(data(1).toString, data(2).toLong, data(3).toLong)
      } else {
        new KaryawanKontrak(data(1).toString, data(2).toInt, data(3).toLong)
      }
    }

    daftar.foreach(x => println(s"${x.nama} ${x.hitungGaji}"))
    println(daftar.map(_.hitungGaji).sum)
  }
}
