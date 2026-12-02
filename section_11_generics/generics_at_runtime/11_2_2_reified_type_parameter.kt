package kotlin_in_action.section_11_generics.generics_at_runtime

// 11.2.2 — Functions with reified type parameters can refer to actual type arguments at runtime

/*
    Reified type parameter — параметр типу, конкретний аргумент якого доступний для використання під час виконання програми.
    - Модифікатор reified можна використовувати лише в inline-функціях, оскільки під час інлайнінгу компілятор
     підставляє конкретний аргумент типу в місце виклику.
    - Дозволяє виконувати перевірки типів (is T), приведення типів (as T, as? T).
*/

// Завдання 1: Реалізувати аналог filterIsInstance(),
// використовуючи reified для фільтрації елементів за типом.
inline fun <reified T> List<*>.selectByType(): List<T>{
    val destination = mutableListOf<T>()
    this.forEach {
        if(it is T) destination.add(it)
    }
    return destination
}

// Завдання 2: Реалізувати сховище налаштувань різних типів
// із типобезпечним отриманням значень через reified та safe cast.
class AppSettings{
    private val storage = mutableMapOf<String, Any>()

    fun set(key: String, value: Any){
        storage[key] = value
        println("Storage key is $key and value is $value")
    }

    @PublishedApi
    internal fun getRaw(key: String): Any? = storage[key]

    inline fun <reified T> get(key: String): T? =
        getRaw(key) as? T
}

fun main() {
    println("Task 1")
    val values = listOf(1, "Kotlin", 2.5, true, "Java", 10)
    println("List: $values")

    println("String: ${values.selectByType<String>()}")
    println("Int: " + values.selectByType<Int>())
    println("Double: " + values.selectByType<Double>())

    println("\nTask 2")
    val settings = AppSettings()

    settings.set("theme", "dark")
    settings.set("fontSize", 16)
    settings.set("notifications", true)

    println("\nString theme: " + settings.get<String>("theme"))
    println("Int font size: "+ settings.get<Int>("fontSize"))
    println("Boolean notification: " + settings.get<Boolean>("notifications"))
    println("Int theme: " + settings.get<Int>("theme"))
    println("String language: " + settings.get<String>("language"))
}