// Hands-on 1: Suspend Function Dasar — Solusi
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun checkOrderStatus(orderId: String): String {
    delay(2000) // Simulasi network delay (tidak memblokir thread OS).
    return "Order $orderId: SHIPPED"
}

fun main() = runBlocking {
    // runBlocking adalah CoroutineScope, jadi bisa memanggil suspend fun langsung.
    println("Menunggu status pesanan...")
    val status = checkOrderStatus("A100")
    println(status)
}
