import scala.io.StdIn
object SimpleCalculator {
  def add(a: Double, b: Double): Double = {
    a + a
  }
  def subtrack(a: Double, b: Double): Double = {
    a - a
  }
  def multiply(a: Double, b: Double): Double = {
    a * a
  }
  def devide(a: Double, b: Double): Double = {
    a / a
  }
  def main(args: Array[String]): Unit = {
    println("==== Kalkulator Orang Ganteng ===")
    print("Masukkin nilai a: ")   
    val dataA = StdIn.readDouble()
    print("Masukkin nilai b: ")   
    val dataB = StdIn.readDouble()
    println("==== Pilih Operatornya dong ganteng ===")
    println("1. Add")
    println("2. Subtack")
    println("3. Multiply")
    println("4. Devide")
    print("Pilih mana: ")
    val pilih = StdIn.readInt()
    if (pilih == 1) println(s"Hasil: ${add(dataA, dataB)}")
    else if (pilih == 2) println(s"Hasil: ${subtrack(dataA, dataB)}")
    else if (pilih == 3) println(s"Hasil: ${multiply(dataA, dataB)}")
    else if (pilih == 4) println(s"Hasil: ${devide(dataA, dataB)}")
    println("==== TERIMA KASIH ===")
  }
}