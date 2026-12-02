package kotlin_in_action.section_11_generics.generics_at_runtime

// 11.2.1 — Limitations to finding type information of a generic class at run time: type checks and casts

/*
    Через type erasure(стирання типу) інформація про type arguments generic-типів стирається у runtime.
    У runtime можна визначити, до якого класу або інтерфейсу належить об'єкт, але не його конкретні аргументи типу.
    - Type checks (is) — для перевірки generic-типів із невідомими аргументами використовується star projection (*),
     наприклад is List<*>. Перевірка з конкретним type argument не можлива
    - Type casts (as, as?) — приведення до generic-типу з конкретним аргументом можливе,
     але супроводжується попередженням Unchecked cast, оскільки компілятор не може гарантувати його коректність.
*/

// Завдання 1: Визначити тип колекції за допомогою star projection
// та вивести її розмір і вміст.
fun describeCollection(value: Any){
    when(value){
        is List<*> -> println("Collection type is List, size is ${value.size}, values: ${value.joinToString()}")
        is Map<*, *> -> println("Map type is Map, size is ${value.size}, values: $value")
        is Set<*> -> println("Set type is Set, size is ${value.size}, values: ${value.joinToString()}")
        else -> println("Unknown type ${value::class}")
    }
}

// Завдання 2: Продемонструвати unchecked cast та його наслідки
// через type erasure. Реалізувати типобезпечний варіант
// перевірки підтипів колекції з відомим аргументом типу.
fun calculateSum(value: Any): Int{
    value as? List<Int> ?: throw IllegalArgumentException("List is expected")
    return value.sum()
}

fun calculateSumSafely(collection: Collection<Int>){
    when(collection){
        is List<Int> -> println("List sum: ${collection.sum()}")
        is Set<Int> -> println("Set sum: ${collection.sum()}")
    }
}

fun main() {
    println("Task 1")
    val list = listOf(1,2,3)
    describeCollection(list)

    val map = mapOf(1 to "one", 2 to "two", 3 to "three")
    describeCollection(map)

    val set = setOf(1,2,3)
    describeCollection(set)

    val array = arrayOf("one", "two", "three")
    describeCollection(array)

    println("\nTask 2")
    val intList = listOf(1, 2, 3)
    println("List sum : ${calculateSum(intList)}")

    // Буде помилка в runtime - List<String> приведеться до List<Int> через as?,
    // бо type argument стерті в runtime - їх неможливо визначити
//    val stringList = listOf("One", "Two", "Three")
//    println(calculateSum(stringList))

    calculateSumSafely(intList)
}