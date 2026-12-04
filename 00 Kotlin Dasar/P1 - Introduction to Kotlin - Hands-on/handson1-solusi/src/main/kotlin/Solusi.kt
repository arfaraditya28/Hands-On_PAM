// Hands-on 1: Variabel, Fungsi & String Template — Solusi

fun describeProfile(nama: String, umur: Int?, kota: String = "Tidak diketahui"): String {
    // safe call (?.) hanya jalan saat umur != null; elvis (?:) memberi fallback.
    val umurText = umur?.let { "$it tahun" } ?: "umur tidak diketahui"
    return "Nama: $nama, Umur: $umurText, Kota: $kota"
}

fun main() {
    println(describeProfile("Andi", 20, "Bandar Lampung"))
    println(describeProfile("Budi", null))
    println(describeProfile(nama = "Citra", umur = 19))
}
