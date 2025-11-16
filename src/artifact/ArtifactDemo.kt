package artifact

fun main() {
    val artifacts: List<MagicItem> = listOf(
        Weapon("Пламенный клинок", 85, "Rare", "огонь", isTwoHanded = false),
        Potion("Зелье невидимости", 30, "Epic", effectDuration = 15, isConsumable = true),
        Relic("Сфера Тьмы", 120, "Epic", "демоническое", charges = 3)
    )

    for (item in artifacts) {
        item.describe()
        println(item.use())
        println()
    }
}