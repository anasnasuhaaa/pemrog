import scala.io.StdIn

object coba {
  def main(args: Array[String]): Unit = {

    def kuadrat(x: Int): Int = x * x
    // lambda functionnya: (x: Int, y: Int) => x + y

    def sumAbs(a: Int, b: Int): Int = {
      val absA = if a > 0 then a else -a
      val absB = if b > 0 then b else -b
      absA + absB // baris terakhir adalah outputnya
    }

    println(kuadrat(4))
    println(sumAbs(5, -4))

    // First class object:
    // 1. Fungsi disimpan dalam variabel
    val add = (x: Int, y: Int) => x + y
    println(add(2, 3))

    // 2. Fungsi sebagai argumen fungsi lain
    def hitung(x: Int, y: Int, operation: (Int, Int) => Int): Int = {
      operation(x, y)
    }
    println(hitung(5, 3, add))

    // 3. Fungsi me-return fungsi lain
    def createMultiplier(factor: Int): Int => Int = { (x: Int) =>
      x * factor
    }
    val multiplyByTwo = createMultiplier(2)
    println(multiplyByTwo(4))

    // Fungsi Murni
    // 1. Input output responsibility -> fokus hitung
    // 2. Deterministik -> output selalu sama
    // 3. Independen dari state luar -> gabutuh variabel luar
    // 4. Tanpa side-effects -> ga ngubah selain perhitungan output

    val a = scala.io.StdIn.readInt()
    println("Nilai a = " + a)
  }
}
