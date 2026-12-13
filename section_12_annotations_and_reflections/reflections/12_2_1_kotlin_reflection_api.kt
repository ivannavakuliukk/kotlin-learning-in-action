package kotlin_in_action.section_12_annotations_and_reflections.reflections

import kotlin_in_action.section_12_annotations_and_reflections.jkid.Person
import kotlin_in_action.section_12_annotations_and_reflections.jkid.Position
import kotlin.reflect.KCallable
import kotlin.reflect.KClass
import kotlin.reflect.KMutableProperty0
import kotlin.reflect.KProperty1
import kotlin.reflect.full.memberProperties
import kotlin.reflect.typeOf

// 12.2.1 - The Kotlin reflection API: KClass, KCallable, KFunction, KProperty

/*
    Kotlin Reflection API дозволяє досліджувати структуру класів і працювати
    з їхніми елементами під час виконання програми.
    - KClass — опис класу. Отримують через MyClass::class або object.javaClass.kotlin.
      Через нього можна дізнатися назву класу, його властивості (memberProperties) та інші члени.
    - KCallable — спільний інтерфейс для функцій і властивостей, тобто всього, що можна викликати.
      Має метод call(varargs args: Any?), який приймає аргументи будь-якої кількості, тому помилки
      виявляються лише під час виконання.
    - KFunction — опис функції. Отримують через ::foo. Окрім call, має типобезпечний виклик invoke:
      помилка в аргументах виявляється вже під час компіляції.
    - KProperty — опис властивості. Значення читають через get, для var (KMutableProperty) змінюють через set.
      KProperty0 — властивість без receiver (для властивостей верхнього рівня), KProperty1 — властивість класу, у get передають об'єкт.
    - KType — опис типу разом з аргументами та nullable (String і String? чи List<Int> і List<String> це різні типи).
      Отримують через returnType властивості, type параметра або функцію typeOf<T>().
*/

// Завдання 2: Отримати посилання на функцію (KFunction), викликати її через call та invoke
// і порівняти, коли виникає помилка при неправильній кількості аргументів.
fun sum(x: Int, y: Int): Int = x + y

// Завдання 3: Працювати з KProperty: прочитати й змінити властивість верхнього рівня (KProperty0)
// та прочитати властивість об'єкта (KProperty1).
var counter = 0

// Завдання 4: Зібрати функції й властивість у спільний список KCallable і викликати їх через call.
fun greet(name: String) = println("Hello, $name")

fun main() {
    // Завдання 1: Отримати KClass об'єкта двома способами, вивести назву класу та його властивості.
    println("Task 1")
    val person = Person(
        name = "Ivanna",
        age = 23,
        email = "ivanna@ivanna.c",
    )
    val kClass: KClass<Person> = Person::class
    val kClass1: KClass<Person> = person.javaClass.kotlin

    println("class name: ${kClass.simpleName}\nproperties:")
    kClass.memberProperties.forEach {
        println(it.name)
    }


    println("\nTask 2")
    // синтетичний компіляційно згенерований тип KFunction2<Int, Int, Int> - не можна явно вказати
    val function = ::sum

    println(function.call(1, 2))
    // помилка в runtime - Callable expects 2 arguments, but 1 were provided.
//    println(function.call(1))

    println(function.invoke(1, 2))
    // помилка компіляції - No value passed for parameter 'y'.
//    println(function.invoke(1))


    println("\nTask 3")
    val topLevelProperty: KMutableProperty0<Int> = ::counter
    println(topLevelProperty.get())
    topLevelProperty.set(1)
    println(topLevelProperty.get())

    val memberProperty: KProperty1<Person, Int> = Person::age
    println(memberProperty.get(person))


    println("\nTask 4")
    val function2 = ::greet
    val property : KProperty1<Person, String> = Person::name
    val callableList: List<KCallable<*>> = listOf(function, function2, property)
    callableList.forEachIndexed { index, it ->
        when (index) {
            0 -> println(it.call(1, 2))
            1 -> it.call("Ivanna")
            else -> println(it.call(person))
        }
    }


    // Завдання 5: Отримати KType різними способами й дослідити тип: nullable, аргументи, порівняння.
    println("\nTask 5")
    // отримуємо KType властивості
    val kTypeProperty = Person::age.returnType
    println(kTypeProperty == typeOf<Int>())

    // функція, яка перевіряє чи тип nullable
    println(typeOf<String>().isMarkedNullable)
    println(typeOf<String?>().isMarkedNullable)

    val kTypeList = typeOf<List<Position>>()
    println(kTypeList.arguments) // type arguments типу, якщо є
    println(kTypeList.classifier) // клас від якого походить тип

    Position::class.memberProperties.forEach { prop->
        println("Name: ${prop.name}, type: ${prop.returnType}")
    }

}