import kotlinx.coroutines.*

fun main() = runBlocking {
    println("ПРОГРАММА УЧЕТА ПИРОЖНЫХ")

    val cakes = arrayOfNulls<Cake>(3)

    println("\nВведите данные для 3 пирожных:\n")

    for (i in cakes.indices) {
        println("Пирожное №${i + 1}:")

        print("Название: ")
        val name = readln()

        print("Тесто: ")
        val dough = readln()

        print("Крем: ")
        val cream = readln()

        print("Вес (г): ")
        val weight = readln().toDouble()

        print("Калорийность (ккал): ")
        val calories = readln().toInt()

        print("Цена (руб): ")
        val price = readln().toDouble()

        cakes[i] = Cake(name, dough, cream, weight, calories, price)
        println("Пирожное №${i + 1} добавлено!\n")
    }

    println("СПИСОК ВВЕДЕННЫХ ПИРОЖНЫХ:")

    cakes.forEachIndexed { index, cake ->
        println("\nПирожное ${index + 1}:")
        cake?.displayInfo()
    }

    print("Введите количество запусков для асинхронной обработки: ")
    val n = readln().toInt()

    println("ЗАПУСК ФУНКЦИЙ:")

    for ((index, cake) in cakes.withIndex()) {
        println("Обработка пирожного №${index + 1}: '${cake?.name}'")

        println("\nФункция 1 (основная программа с задержкой):")
        cake?.processWithDelay()

        println("\nФункция 2 (сопрограмма, $n запусков):")

        val job = launch {
            cake?.processMultipleTimes(n)
        }

        job.join()

        println("\nВсе операции с пирожным №${index + 1} завершены!")
    }

    println("ПРОГРАММА ЗАВЕРШЕНА!")
}