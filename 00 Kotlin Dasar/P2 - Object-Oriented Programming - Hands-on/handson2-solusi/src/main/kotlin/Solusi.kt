// Hands-on 2: Interface & Data Class — Solusi

interface Payable {
    fun calculateSalary(): Double
}

// data class otomatis menghasilkan equals/hashCode/toString/copy.
data class Employee(
    val name: String,
    val baseSalary: Double,
    val bonus: Double
) : Payable {
    override fun calculateSalary(): Double = baseSalary + bonus
}

fun main() {
    val alice = Employee("Alice", baseSalary = 5_000_000.0, bonus = 500_000.0)

    // copy() menyalin objek lalu mengubah hanya field yang disebut.
    val bob = alice.copy(name = "Bob")

    println("Gaji ${alice.name}: ${alice.calculateSalary()}")
    println("Gaji ${bob.name}: ${bob.calculateSalary()}")

    // equals() data class membandingkan isi, bukan referensi.
    val aliceDuplicate = alice.copy()
    println("alice == aliceDuplicate? ${alice == aliceDuplicate}")

    println(alice)
}
