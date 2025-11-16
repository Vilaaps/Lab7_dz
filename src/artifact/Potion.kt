package artifact

class Potion(
    name: String,
    power: Int,
    rarity: String,
    val effectDuration: Int,
    val isConsumable: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        val usage = if (isConsumable) "одноразовое" else "многоразовое"
        println("Зелье: $name | Сила: $power | Редкость: $rarity | Длительность: ${effectDuration}с | $usage")
    }

    override fun use(): String {
        return if (isConsumable) {
            "Выпито! Эффект длится $effectDuration секунд"
        } else {
            "Активировано! Эффект длится $effectDuration секунд"
        }
    }
}