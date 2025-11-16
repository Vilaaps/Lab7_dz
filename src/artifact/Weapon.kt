package artifact

class Weapon(
    name: String,
    power: Int,
    rarity: String,
    val damageType: String,
    val isTwoHanded: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        val hands = if (isTwoHanded) "требует две руки" else "одноручное"
        println("Оружие: $name | Сила: $power | Редкость: $rarity | Тип урона: $damageType | $hands")
    }

    override fun use(): String {
        return "Наносит $damageType урон силой $power"
    }
}