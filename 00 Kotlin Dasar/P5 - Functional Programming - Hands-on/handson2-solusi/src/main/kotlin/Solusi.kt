// Hands-on 2: Lambda vs Function Reference — Solusi

fun isEvenLength(s: String): Boolean = s.length % 2 == 0

fun toUpper(s: String): String = s.uppercase()

fun main() {
    val mahasiswa = listOf("Andi", "Budi", "Citra", "Dewi", "Eka", "Fajar")

    // Pipeline dengan lambda inline.
    val hasilLambda = mahasiswa
        .filter { it.length % 2 == 0 }
        .map { it.uppercase() }

    // Pipeline identik memakai function reference (::fungsi).
    val hasilReference = mahasiswa
        .filter(::isEvenLength)
        .map(::toUpper)

    println("Lambda   : $hasilLambda")
    println("Reference: $hasilReference")
    println("Sama? ${hasilLambda == hasilReference}")
}
