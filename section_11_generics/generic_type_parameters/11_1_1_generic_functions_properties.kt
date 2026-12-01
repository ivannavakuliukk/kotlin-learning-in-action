package kotlin_in_action.section_11_generics.generic_type_parameters

// 11.1.1 — Functions and properties that work with generic types

/*
    Generic-функції — функції, які мають параметри типу та можуть працювати з різними типами даних.
    - Параметри типу оголошуються в кутових дужках перед назвою функції: fun <T> process(value: T).
    - Аргументи типу можна передавати явно або дозволити компілятору визначити їх автоматично (type inference).
    - Функція може мати декілька параметрів типу, наприклад <T, R>.
    - Generic-функції можуть бути звичайними або extension-функціями.
    - Властивості також можуть мати власні параметри типу, але лише якщо вони є extension-властивостями.
*/

// Завдання 1: Реалізувати generic-функцію для обміну двох елементів
// змінюваного списку за їхніми індексами.
fun <T> swap(list: MutableList<T>, firstIndex: Int, secondIndex: Int) {
    if(firstIndex !in list.indices || secondIndex !in list.indices) {
        println("Out of bounds")
        return
    }
    if (firstIndex == secondIndex) return
    val temp = list[firstIndex]
    list[firstIndex] = list[secondIndex]
    list[secondIndex] = temp
}

// Завдання 2: Створити generic extension-функцію для пошуку
// дублікатів у списку та повернення їх у вигляді множини.
fun <T> List<T>.findDuplicates(): Set<T>{
    return this.groupBy { it }.mapValues { it.value.size }
        .filterValues{ it >1 }.keys
}

// Завдання 3: Створити generic extension-властивість для
// отримання середнього елемента списку або null, якщо він порожній.
// Для парної кількості елементів повертати правий із центральних.
val <T> List<T>.middleElement: T?
    get() = if (isEmpty()) null else this[size / 2]

fun main() {
    println("Task 1")
    val stringList = mutableListOf("One", "Two", "Three", "Four")
    println("List: $stringList")
    swap<String>(stringList, 1, 3) // явне вказування type argument
    println("Swapped list: $stringList")

    val intList = mutableListOf(1, 2, 3, 4)
    println("List: $intList")
    swap(intList, 1, 3)
    println("Swapped list: $intList")


    println("\nTask 2")
    val duplicateStringList = mutableListOf("One", "Two", "Three", "Four", "Two", "One", "One")
    println("List: $duplicateStringList")
    println("duplicates: ${duplicateStringList.findDuplicates()}")

    val duplicateIntList = mutableListOf(1, 1, 2, 3, 3, 4, 5, 5, 5, 6)
    println("list: $duplicateIntList")
    println("duplicates: ${duplicateIntList.findDuplicates()}")


    println("\nTask 3")
    val list = mutableListOf(1, 2, 3, 4, 5)
    println("list: $list")
    println("middle element: ${list.middleElement}")

    list.add(6)
    println("list: $list")
    println("middle element: ${list.middleElement}")
}