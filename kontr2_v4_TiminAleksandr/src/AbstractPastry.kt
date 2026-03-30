abstract class AbstractPastry : BakeryProduct {
    abstract var name: String
    abstract var dough: String
    abstract var cream: String
    abstract var weight: Double
    abstract var calories: Int
    abstract var price: Double

    override fun displayInfo() {
        println("""
            Пирожное: $name
            Тесто: $dough
            Крем: $cream
            Вес: $weight г
            Калорийность: $calories ккал
            Цена: ${String.format("%.2f", price)} руб.
        """.trimIndent())
    }
}