package kotlin_in_action.section_13_dsl_constructions.practice_examples

// 13.4.1 - Chaining infix calls: The should function in test frameworks

/*
    Infix-виклики роблять DSL схожим на природну мову: перевірка в тестовому фреймворку читається
    як речення, наприклад "kotlin" should startWith("kot"), замість s.should(startWith("kot")).
    - Приклад із практики — DSL тестових фреймворків (Kotest): should — infix-extension для будь-якого типу,
      яка приймає об'єкт-перевірку (matcher) і запускає його на значенні.
*/

// Завдання 1: Реалізувати спрощену версію DSL тестового фреймворку (на кшталт Kotest):
// infix-функцію should та інтерфейс перевірки Matcher, дві перевірки для рядків (початок і кінець)
// і застосувати їх у записі, що читається як речення.
interface Matcher<T>{
    fun test(value: T)
}

fun startWith(prefix: String): Matcher<String> {
    return object :Matcher<String>{
        override fun test(value: String) {
            if(!value.startsWith(prefix, ignoreCase = true)){
                throw AssertionError("Value does not start with $prefix")
            }
        }
    }
}

fun endWith(postfix: String): Matcher<String> {
    return object :Matcher<String>{
        override fun test(value: String) {
            if(!value.endsWith(postfix, ignoreCase = true)){
                throw AssertionError("Value does not end with $postfix")
            }
        }
    }
}

infix fun <T> T.should(matcher: Matcher<T>) = matcher.test(this)

fun main() {
    println("Task 1")
    val word = "Kotlin"
    try {
        word should startWith("kot")
        word should endWith("kot")
    }catch(e: AssertionError) {
        println(e.message.toString())
    }
}