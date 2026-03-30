import kotlinx.coroutines.delay

class Cake(
    override var name: String,
    override var dough: String,
    override var cream: String,
    override var weight: Double,
    override var calories: Int,
    override var price: Double
) : AbstractPastry() {
    suspend fun processWithDelay() {
        println("Начинаем обработку пирожного '$name'...")
        delay(2000)
        println("✓ Пирожное '$name' успешно обработано!")
        displayInfo()
    }

    suspend fun processMultipleTimes(n: Int) {
        repeat(n) { index ->
            println("[${index + 1}/$n] Обработка пирожного '$name'...")
            delay(1000)
            println("  → Калорийность: $calories ккал, Цена: ${String.format("%.2f", price)} руб.")
        }
        println("Завершена обработка пирожного '$name' ($n раз)")
    }
}