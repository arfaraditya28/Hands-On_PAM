// Hands-on 3: Loops, Ranges & Null Safety — Solusi

class ScoreBoard(private val skorMentah: List<Int?>) {
    // filterNotNull() membuang semua elemen null dari list.
    val skorValid: List<Int> = skorMentah.filterNotNull()

    fun skorKelulusan(batasLulus: Int): List<Int> =
        skorValid.filter { it >= batasLulus }.sortedDescending()
}

fun cetakRentangGanjil(sampai: Int) {
    // Range `1..sampai step 2` hanya mencakup bilangan ganjil.
    for (i in 1..sampai step 2) {
        print("$i ")
    }
    println()
}

fun main() {
    val papan = ScoreBoard(listOf(85, null, 72, 90, null, 55, 100))
    println("Skor lulus (>= 70): ${papan.skorKelulusan(70)}")

    cetakRentangGanjil(10)
}
