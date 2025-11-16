package Transport

class Horse : Transport("Лошадь", 60, 2) {
    override fun move() {
        println("скачет по равнинам")
    }

    override fun specialAbility() {
        println("может ускориться в бою")
    }
}
