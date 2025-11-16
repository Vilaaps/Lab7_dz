package Transport

open class Transport(
    val name: String,
    val speed: Int,
    val capacity: Int
) {
    open fun describe() {
        println("$name: скорость $speed, вместимость $capacity персонажей")
    }

    open fun move() {
        println("двигается")
    }

    open fun specialAbility() {
    }
}