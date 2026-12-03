package kotlin_in_action.section_11_generics.variance
import kotlin.reflect.KClass

// 11.3.6 - Star projection: Using the * character to indicate a lack of information about a generic argument

/*
    Star projection (*) означає, що конкретний аргумент типу невідомий. Компілятор залишає лише безпечні операції:
    - Читати можна, але результат матиме тип Any? — найширший тип.
    - Записувати не можна, оскільки невідомо, який тип значення очікує об'єкт (параметр має тип Nothing).

    Для різних варіантностей:
    - Коваріантність <out T>: Producer<*> еквівалентний Producer<out Any?>. Читати можна, записувати — ні.
    - Контрваріантність <in T>: Consumer<*> еквівалентний Consumer<in Nothing>.Передати значення неможливо, оскільки
     Nothing не має екземплярів.
    - Інваріантність <T>: Читати можна як Any?, записувати — ні.
*/

// Завдання 1
// Дослідити star projection на прикладі Producer<*>, Consumer<*>
// та Storage<*>. Перевірити доступність операцій читання
// і запису для кожного типу
interface Producer<out T> { fun produce(): T }
interface Consumer<in T> { fun consume(item: T) }
interface Storage<T> {
    fun get(): T
    fun set(item: T)
}

// Приклад з книги: реєстр валідаторів
//
// Ідея: хочемо зберігати валідатори для РІЗНИХ типів (String, Int...)
// в одній мапі, а потім діставати їх уже типізованими.
//
// Ключові поняття:
// 1. FieldValidator<in T>  - контраваріантний: T використовується лише
//    як параметр (на вході), тому він Consumer.
// 2. FieldValidator<*>     - star projection: "тип невідомий".
//    Для контраваріантного типу це те саме, що FieldValidator<in Nothing>.
// 3. Nothing - тип без значень. Параметр типу Nothing не можна передати
//    ніяким значенням, тому validate() на FieldValidator<*> викликати
//    неможливо.
// 4. Type erasure: під час виконання JVM не знає про T. Бачить просто
//    FieldValidator, тому приведення до FieldValidator<T> неперевірюване
//    (unchecked cast).
interface FieldValidator<in T> {
    fun validate(input: T): Boolean
}

object StringValidator : FieldValidator<String> {
    override fun validate(input: String) = input.isNotBlank()
}

object IntValidator : FieldValidator<Int> {
    override fun validate(input: Int) = input >= 0
}

object Validators {
    private val validators = mutableMapOf<KClass<*>, FieldValidator<*>>()

    fun <T : Any> register(kClass: KClass<T>, validator: FieldValidator<T>) {
        validators[kClass] = validator
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> get(kClass: KClass<T>): FieldValidator<T> =
        validators[kClass] as? FieldValidator<T> ?: throw IllegalArgumentException(
            "No validator for ${kClass.simpleName}"
        )
}

fun main() {
    println("Task 1")
    val producer: Producer<*> = object : Producer<String> {
        override fun produce() = "hello"
    }
    val consumer: Consumer<*> = object : Consumer<String> {
        override fun consume(item: String) = println(item)
    }
    val storage: Storage<*> = object : Storage<String> {
        private var value = "start"
        override fun get() = value
        override fun set(item: String) { value = item }
    }

// a: компілюється. Producer<*> це Producer<out Any?>, читати можна, результат має тип Any?
    val a = producer.produce()
// b: НЕ компілюється. Consumer<*> це Consumer<in Nothing>, параметр має тип Nothing, а "text" не Nothing
//    val b = consumer.consume("text")
// c: компілюється. Для читання Storage<*> це Storage<out Any?>, результат має тип Any?
    val c = storage.get()
// d: НЕ компілюється. Для запису Storage<*> це Storage<in Nothing>, set() приймає лише Nothing
//    val d = storage.set("text")

    println("Example from book")
    Validators.register(String::class, StringValidator)
    Validators.register(Int::class, IntValidator)

    println(Validators.get(String::class).validate("hello"))
    println(Validators.get(Int::class).validate(-5))

    // Без приведення типів не вийде:
//     val raw: FieldValidator<*> = StringValidator
    // raw.validate("hello")   // ПОМИЛКА: параметр має тип Nothing
}