package kotlin_in_action.section_13_dsl_constructions.invoke_convention

// 13.3.1 - The invoke convention: Objects called as functions

/*
    Конвенція invoke дозволяє викликати об'єкт так, ніби це функція: obj(args) компілюється в obj.invoke(args).
    - Для цього клас оголошує функцію invoke з модифікатором operator.
    - Параметрів і тип результату в invoke довільні, також можна оголосити кілька перевантажених варіантів.

     Функціональні типи побудовані на цій самій конвенції: лямбда є об'єктом інтерфейсу FunctionN
     з методом invoke, тому f(x) і f.invoke(x) еквівалентні.
*/

// Завдання 1: Створити клас, об'єкт якого можна викликати як функцію через operator fun invoke,
// і застосувати його до значень.
class Discount(
    val percent : Int
){
    operator fun invoke(price : Int): Int = price - price * percent/100
    override fun toString(): String = "($percent%)"
}

// Завдання 2: Створити клас, який змінює свій стан при кожному виклику як функції.
class Counter{
    var accessCount = 0
    operator fun invoke() = accessCount++
    override fun toString(): String =
        "access to object was made $accessCount ${if(accessCount == 1) "time" else "times"}"
}

// Завдання 3: Оголосити кілька варіантів invoke з різними типами параметрів
// і перевірити, як компілятор обирає потрібний.
class Formatter{
    // це схоже на звичайне перевантаження функцій, однак invoke викликається на об'єкті, а не за ім'ям функції
    operator fun invoke(string : String) = string
    operator fun invoke(int: Int) = int.toString()
    operator fun invoke(string: String, int: Int) = "$string $int"
}

fun main() {
    println("Task 1")
    val discount1 = Discount(10)
    val discount2 = Discount(25)
    val price = 100
    // discount1(price) компілюється до discount1.invoke(price)
    println("Price $price, discount $discount1, price after discount: ${discount1(price)}")
    println("Price $price, discount $discount2, price after discount: ${discount2.invoke(price)}")

    println("\nTask 2")
    val counter = Counter()
    counter()
    println(counter)
    counter()
    counter()
    println(counter)

    println("\nTask 3")
    val formatter = Formatter()
    println("string: ${formatter("name")}")
    println("int: ${formatter(23)}")
    println("string + int: ${formatter("name", 23)}")

}