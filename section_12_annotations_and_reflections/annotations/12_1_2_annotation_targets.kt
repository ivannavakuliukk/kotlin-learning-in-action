@file:JvmName("GoodsHelpers")
package kotlin_in_action.section_12_annotations_and_reflections.annotations

// 12.1.2 - Specifying the exact declaration an annotation refers to: Annotation targets

/*
    Use-site target — вказує, до якого саме елемента Kotlin-оголошення застосувати анотацію.
    Синтаксис: @target:Annotation, наприклад @set:Deprecated(...).
    - Одне Kotlin-оголошення породжує кілька JVM-елементів: параметр конструктора, властивість, поле, геттер, сеттер.
    - Без явного таргета Kotlin обирає перший допустимий для анотації: param → property → field.
    - Основні таргети: property (Kotlin-властивість, невидима для Java), field, get, set, param,
      receiver, file (весь файл, пишеться перед package).
    - @file:JvmName змінює ім'я класу, який Kotlin генерує для функцій верхнього рівня файлу.
*/

// Завдання 1: Застосувати анотації з use-site target до властивостей класу.
// Позначити застарілим лише сеттер (@set:Deprecated), а для Java змінити ім'я геттера (@get:JvmName)
class Goods(
    val name: String,
    @set:Deprecated("Writing to this property will become impossible soon", level = DeprecationLevel.WARNING)
    var price: Int
){
    @get:JvmName("isExpensive")
    val expensive: Boolean
        get() = price > 100
}

// Завдання 2: Застосувати анотацію Suppress до receiver функції-розширення.
fun @receiver:Suppress("UnusedReceiverParameter") Goods.blackFridayPrice(): Int{
    return (1..10).random()
}

// Завдання 3: Змінити ім'я згенерованого класу для функцій верхнього рівня файлу (@file:JvmName).
fun formatPrice(price: Int): String = "$price UAH"

fun main() {
    println("Task 1")
//    @set: робить застарілим лише запис price, читання лишається нормальним.
//    Без use-site target @Deprecated потрапила б на property: перекреслювалось би й читання, і запис
    val goods = Goods("Coffee", 30)
    println(goods.price)
    goods.price = 40

    // у Java завдяки анотації JvmName можна викликати гетер isExpensive() а не стандартний getExpensive()
    println(goods.expensive)

    println("\nTask 2")
    println(goods.blackFridayPrice())
}