fun main() {
    val time = 7300

    println("Иванов Евгений")

    println(agoToText(time))

    commission()
}

fun agoToText(time: Int) = when (time) {
    in 0 .. 60 -> "был(а) только что"
    in 61 .. 60 * 60 -> "был(а) ${formatMinute(time/60)} назад"
    in 60 * 60 + 1 .. 24 * 60 * 60 -> "был(а) ${time/60/60} ${formatHour(time/60/60)} назад"
    in 24 * 60 * 60 + 1 .. 24 * 60 * 60 * 2 -> "был(а) вчера"
    in 24 * 60 * 60 * 2 + 1 .. 24 * 60 * 60 * 3 -> "был(а) позавчера"
    else -> "был(а) давно"
}

fun formatMinute(time: Int): String = when (time) {
    1, 21, 31, 41, 51 -> "минуту"
    2, 3, 4, 22, 32, 42, 52 -> "минуты"
    5, 25, 35, 45, 55 -> "минут"
    in 6 .. 9 -> "минут"
    in 11 .. 14 -> " инут"
    in 0..59 -> "минут"
    else -> "1 час"
}

fun formatHour(time: Int): String = when (time) {
    1, 21 -> "час"
    2, 3, 4, 22, 23, 24 -> "часа"
    else -> "часов"
}

fun commission() {
    val amount = 78000
    val monthAmount = 50000
    val card = "Mastercard"

    println(typeOfCard(card, monthAmount, amount))
    println(typeOfCard(amount = amount))
}

fun typeOfCard(card: String = "Мир", transferSumMonth: Int = 0, amount: Int): String {
    var commission = 0.0
    if(transferSumMonth > 600_000) {
        return "Лимит за этот месяц превышен"
    } else if(amount > 150_000){
        return "Лимит за этот день превышен"
    } else if (card == "Mastercard") {
        commission = 0.0
        if(amount > 75_000) {
            commission = (amount - 75_000)  * 0.006 +20
        }
    } else if (card == "Visa") {
        val transfer  = amount * 0.0075
        commission = if (transfer < 35)  35.0 else transfer
    } else if (card == "Мир") {
        commission = 0.0
    }
    return "Коммисия составит $commission рублей"
}