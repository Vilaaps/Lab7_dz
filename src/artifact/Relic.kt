package artifact

class Relic(
    name: String,
    power: Int,
    rarity: String,
    val origin: String,
    var charges: Int
) : MagicItem(name, power, rarity) {

    override fun describe() {
        println("Реликвия: $name | Сила: $power | Редкость: $rarity | Происхождение: $origin | Заряды: $charges")
    }

    override fun use(): String {
        if (charges > 0) {
            charges--
            return "Использовано! Осталось зарядов: $charges"
        } else {
            return "Нет зарядов!"
        }
    }
}