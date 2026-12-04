// Hands-on 2: Grouping & Aggregation — Solusi

data class Transaksi(val id: String, val kategori: String, val nominal: Int)

// groupBy mengelompokkan per kategori, mapValues menjumlahkan nominal tiap grup.
fun totalPerKategori(transaksi: List<Transaksi>): Map<String, Int> =
    transaksi.groupBy { it.kategori }
        .mapValues { (_, daftar) -> daftar.sumOf { it.nominal } }

// associateBy membangun Map<id, Transaksi> untuk lookup cepat by ID.
fun transaksiById(transaksi: List<Transaksi>): Map<String, Transaksi> =
    transaksi.associateBy { it.id }

fun main() {
    val transaksi = listOf(
        Transaksi("TRX01", "Makanan", 50_000),
        Transaksi("TRX02", "Transportasi", 20_000),
        Transaksi("TRX03", "Makanan", 35_000),
        Transaksi("TRX04", "Hiburan", 100_000),
        Transaksi("TRX05", "Transportasi", 15_000)
    )

    println("Total per kategori: ${totalPerKategori(transaksi)}")

    val byId = transaksiById(transaksi)
    println("Cari TRX03: ${byId["TRX03"]}")
}
