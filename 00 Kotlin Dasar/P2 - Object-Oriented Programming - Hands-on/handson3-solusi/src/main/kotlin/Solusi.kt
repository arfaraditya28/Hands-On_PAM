// Hands-on 3: Sealed Class untuk State — Solusi

// Sealed class: subclass-nya terbatas & diketahui di compile time.
sealed class NetworkResult

// object untuk state tanpa data (singleton).
object Loading : NetworkResult()
data class Success(val data: String) : NetworkResult()
data class Error(val message: String) : NetworkResult()

// when exhaustive — kompiler memaksa semua subclass ditangani.
fun describe(result: NetworkResult): String =
    when (result) {
        is Loading -> "Sedang memuat..."
        is Success -> "Berhasil: ${result.data}"
        is Error -> "Gagal: ${result.message}"
    }

fun main() {
    println(describe(Loading))
    println(describe(Success("Data pengguna berhasil diambil")))
    println(describe(Error("Koneksi terputus")))
}
