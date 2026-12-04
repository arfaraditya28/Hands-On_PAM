// Hands-on 3: Kotlin Sugar — try-expression, require(), error(), multi-catch — Solusi

data class Tiket(val nama: String, val umur: Int)

fun parseTiket(input: String): Tiket {
    val bagian = input.split("/")

    // require() melempar IllegalArgumentException jika syarat tak terpenuhi.
    require(bagian.size == 2) { "Format harus 'nama/umur', diterima: $input" }

    val nama = bagian[0]

    // try sebagai expression: nilainya diassign ke umur.
    val umur: Int = try {
        bagian[1].toInt()
    } catch (e: NumberFormatException) {
        // error() melempar IllegalStateException.
        error("Umur tidak valid: ${bagian[1]}")
    }

    require(umur >= 0) { "Umur tidak boleh negatif" }
    require(nama.isNotEmpty()) { "Nama tidak boleh kosong" }

    return Tiket(nama, umur)
}

fun main() {
    val inputs = listOf("Budi/25", "Siti/17", "format-salah", "Andi/bukan-angka", "/30")

    for (input in inputs) {
        try {
            println(parseTiket(input))
        } catch (e: IllegalArgumentException) {
            println("Argumen tidak valid: ${e.message}")
        } catch (e: IllegalStateException) {
            println("State tidak valid: ${e.message}")
        }
    }
}
