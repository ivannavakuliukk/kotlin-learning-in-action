package kotlin_in_action.section_11_generics.generic_type_parameters

import kotlin_in_action.Product

// 11.1.4 — Excluding nullable type arguments by explicitly marking type parameters as non-null

/*
    За замовчуванням верхньою межею параметра типу є Any?, тому допускаються як nullable, так і non-nullable аргументи типу.
    - T : Any — забороняє використання nullable-аргументів типу.
    - T & Any (definitely non-nullable type) — гарантує ненульовий тип у конкретному місці, навіть якщо сам параметр типу
    T допускає nullable-типи. Переважно використовується для сумісності з Java та перевизначення методів з анотацією @NotNull.
    Для використання T & Any параметр типу T повинен мати nullable верхню межу.
*/

// Завдання 1: Реалізувати generic-кеш із забороною nullable
// ключів та значень.
class Cache<K: Any, V: Any>{
    private val map = mutableMapOf<K,V>()

    fun put(key: K, value: V) {
        map[key] = value
    }

    fun get(key: K): V? = map[key]

    fun contains(key: K): Boolean = map.containsKey(key)

    fun remove(key: K){
        map.remove(key)
    }

    fun clear(){ map.clear() }

}

// Завдання 2: Реалізувати Java-інтерфейс DataStorage у Kotlin,
// використовуючи позначення типу параметра одного з методів definitely non-nullable.
class MemoryStorage<T>: DataStorage<T>{
    private val list = mutableListOf<T>()

    override fun save(value: T) {
        list.add(value)
    }

    override fun saveNonNull(value: T & Any) {
        list.add(value)
    }

    fun getAll(): List<T?> = list.toList()
}

fun main() {
    println("Task 1")

    val cache = Cache<String, Product>()

    cache.put("P1", Product("Laptop", 35000))
    cache.put("P2", Product("Mouse", 800))

    println("Product P1: ${cache.get("P1")}")
    println("Contains P2: ${cache.contains("P2")}")

    cache.remove("P1")
    println("P1 after removal: ${cache.get("P1")}")

    cache.clear()
    println("Contains P2 after clear: ${cache.contains("P2")}")

    // Компіляційна помилка, бо T:Any не допускає null
    // val nullableCache = Cache<String?, Product?>()
    // cache.put("P3", null)


    println("\nTask 2")

    val storage = MemoryStorage<String?>()
    storage.save("Kotlin")
    storage.save(null)
    storage.saveNonNull("Java")
    // Помилка компіляції, бо встановлене обмеження definitely non-nullable
    // storage.saveNonNull(null)

    println("Stored values: ${storage.getAll()}")
}