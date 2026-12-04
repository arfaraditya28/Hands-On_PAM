// Hands-on 1: Class & Inheritance — Solusi

open class Vehicle(val name: String, val maxSpeed: Int) {
    open fun describe(): String = "$name dapat melaju hingga $maxSpeed km/h"
}

// Meneruskan maxSpeed ke constructor base, lalu override describe().
class Car(name: String, val numberOfDoors: Int) : Vehicle(name, 180) {
    override fun describe(): String =
        "$name dapat melaju hingga $maxSpeed km/h dan punya $numberOfDoors pintu"
}

class Motorcycle(name: String, val hasSidecar: Boolean) : Vehicle(name, 220) {
    override fun describe(): String {
        val info = if (hasSidecar) "dengan sidecar" else "tanpa sidecar"
        return "$name dapat melaju hingga $maxSpeed km/h ($info)"
    }
}

fun main() {
    val vehicles = listOf<Vehicle>(
        Car("Toyota", numberOfDoors = 4),
        Motorcycle("Ninja", hasSidecar = false)
    )

    // Polymorphism: describe() yang dipanggil adalah versi subclass.
    vehicles.forEach { println(it.describe()) }
}
