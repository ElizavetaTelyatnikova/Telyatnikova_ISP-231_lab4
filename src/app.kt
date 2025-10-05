fun main() {
    //1
    println("1 задание")
    showGameLogo()
    showGameLogo()
    //2
    println("2 задание")
    showEnemy("Nastya", 20)
    showEnemy("Liza", 176)
    //3
    println("3 задание")
    spawnEnemy("Nastya")
    spawnEnemy("Liza", isBoss = true)
    //4
    println("4 задание")
    spawnEnemy("Mika", 300)
    spawnEnemy("Король Тьмы", 500, true)
    //5
    println("5 задание")
    println(calculateXP(5))
    //6
    println("6 задание")
    println(checkInventory("Меч"))
    println(checkInventory("Зелье"))
    //7
    println("7 задание")
    castSpell()
    castSpell("patronum")
    castSpell("patronum", 100)
    //8
    println("8 задание")
    println(createWeapon("AK-47"))
    println(createWeapon("AK-47", 40))
    println(createWeapon(50, true))
    println(createWeapon(50, false))
    //9
    println("9 задание")
    heal()
    heal(50)
    heal(50, true)
    heal(50, false)
}

fun showGameLogo() {
    println("=== EPIC QUEST ===")
}

fun showEnemy(name: String, level: Int) {
    println("Враг: $name (Уровень: $level)")
}

fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
    println("Враг: $name (Здоровье: $health HP${if (isBoss) " | БОСС!" else ""})")
}

fun calculateXP(level: Int): Int {
    return level * 1000
}

fun checkInventory(item: String): Boolean {
    if (item == "Меч") {
        return true
    }
    return false
}

fun castSpell() {
    println("Каст случайного заклинания!")
}

fun castSpell(spell: String) {
    println("Каст заклинания $spell!")
}

fun castSpell(spell: String, power: Int) {
    println("Каст $spell с силой $power!")
}

fun createWeapon(name: String): String {
    return "Оружие: $name"
}

fun createWeapon(name: String, damage: Int): String {
    return "Оружие: $name (Урон:$damage)"
}

fun createWeapon(damage: Int, isMagic: Boolean): String {
    return "${if (isMagic) "Магическое" else "Обычное"} оружие (Урон: $damage)"
}

fun heal() {
    println("лечит 10 HP")
}

fun heal(amount: Int) {
    println("Лечит $amount HP")
}

fun heal(amount: Int, isPotion: Boolean) {
    if (isPotion) {
        println("Выпито зелье (+$amount HP)")
    } else {
        println("Заклинание лечения (+$amount HP)")
    }
}