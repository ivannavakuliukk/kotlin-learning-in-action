package kotlin_in_action.section_11_generics.generic_type_parameters

// 11.1.3 - Restricting the type a generic class or function can use: Type parameter constraints

/*
    Type parameter constraints — обмеження параметрів типу, які визначають, які типи можуть використовуватися як аргументи типу.
    - Верхня межа (upper bound) задається через : після параметра типу. За замовчуванням верхньою межею є Any?.
    - Аргумент типу повинен відповідати зазначеній верхній межі або бути її підтипом.
    - Обмеження дозволяють використовувати методи та властивості зазначеного типу.
    - Декілька обмежень задаються через where. Аргумент типу повинен задовольняти їх усі.
*/

// Завдання 1: Реалізувати generic-функцію для обчислення
// середнього арифметичного з обмеженням типу Number.
fun <T: Number> calculateAverage(list: List<T>): Double {
    if(list.isEmpty()) return 0.0
    return list.map { it.toDouble() }.average()
}


// Завдання 2: Створити generic-клас для пошуку найбільшого
// елемента списку з обмеженням типу Comparable<T>.
class MaxFinder<T: Comparable<T>>(
    val list: List<T>
){
    fun findMax(): T?{
        if(list.isEmpty()) return null
        var max = list[0]
        list.forEach {
            if(it > max) max = it
        }
        return max
    }
}

// Завдання 3: Реалізувати валідацію тексту, наклавши
// два обмеження на параметр типу через where: CharSequence та Comparable<T>.
fun <T> validateText(value: T, upperLimit: T): Boolean
    where T: CharSequence, T: Comparable<T>
{
        return value.length >= 3 && value < upperLimit
}

fun main() {
    println("Task 1")

    val doubleList = listOf(1.1, 2.2, 3.3, 4.4)
    println("List: $doubleList")
    println("average: ${calculateAverage(doubleList)}")

    val intList = listOf(1, 2, 3, 4, 5)
    println("List: $intList")
    println("average: ${calculateAverage(intList)}")
    // Не буде працювати бо String не реалізує клас Number
//    val average = calculateAverage(listOf<String>("One", "Two"))


    println("\nTask 2")
    val maxFinderInt = MaxFinder(intList)
    println("List: ${maxFinderInt.list}")
    println("max: ${maxFinderInt.findMax()}")

    val maxFinderString = MaxFinder(listOf("c", "b", "a", "f", "d"))
    println("List: ${maxFinderString.list}")
    println("max: ${maxFinderString.findMax()}")
    // Не спрацює бо Product не реалізовує Comparable
//    val myMaxFinder = MaxFinder(listOf<Product>(Product("coffee", 20)))


    println("\nTask 3")
    val upperLimit = "zzz"
    val texts = listOf("apple", "ab", "kotlin", "zzz", "zzzz")

    println("Upper limit: $upperLimit")
    texts.forEach {
        println("Text: $it | Valid: ${validateText(it, upperLimit)}")
    }
}