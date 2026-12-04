// Hands-on 1: Try-Catch-Finally Dasar — Solusi

fun safeDivide(a: Int, b: Int): Int {
    return try {
        a / b
    } catch (e: ArithmeticException) {
        println("Error: ${e.message}")
        0 // nilai default saat pembagian nol
    } finally {
        // finally SELALU jalan, baik sukses maupun error.
        println("safeDivide($a, $b) selesai diproses")
    }
}

fun main() {
    println("Hasil 1: ${safeDivide(10, 2)}")
    println("Hasil 2: ${safeDivide(10, 0)}")
    println("Hasil 3: ${safeDivide(9, 3)}")
}
