package Transport

fun main() {
    val transports: List<Transport> = listOf(
        Horse(),
        Dragon(),
        Boat(),
        Teleport()
    )

    for (t in transports) {
        t.describe()
        t.move()
        t.specialAbility()
        println()
    }
}