package kotlin_in_action.section_10_higher_order_functions.returning_from_lambdas

import kotlin_in_action.Movie
import kotlin_in_action.movies

// 10.3.3 — Anonymous functions: Local returns by default

/*
    Anonymous function (анонімна функція) — функція без імені, яка оголошується за допомогою ключового слова fun.
    Як і лямбда, може зберігатися у змінній, передаватися як аргумент або повертатися з іншої функції.
    Основна відмінність від лямбди полягає в поведінці return - він завжди є локальним.
    Використовувати мітки для цього не потрібно. Особливості анонімних функцій:
    - Дозволяють явно зазначати тип повернення.
    - Підтримують block body та expression body.
    - Типи параметрів можуть виводитися з контексту.
    На практиці використовуються як альтернатива лямбдам для скорочення коду в якому багато return з label
*/

// Завдання 1: Реалізувати виведення додатних чисел через лямбду та анонімну
// функцію. Порівняти поведінку return в обох випадках.
fun printNumbersWithLambda(numbers: List<Int>){
    numbers.forEach{
        if (it <= 0) return
        print("$it ")
    }
    print("Completed")
}

fun printNumbersWithAnonymousFunction(numbers: List<Int>){
    numbers.forEach(fun(number){
        if(number <= 0) return
        print("$number ")
    })
    print("Completed")
}

// Завдання 2: Відфільтрувати фільми за рейтингом та роком випуску,
// передавши у filter анонімну функцію з локальними return.
fun selectMovies(movies: List<Movie>): List<Movie>{
    return movies.filter(fun(movie): Boolean{
        when{
            movie.rating < 7.0 -> return false
            movie.year < 2010 -> return false
        }
        return true
    })
}

fun main() {
    println("Task 1")
    val numbers = listOf(5, 10, -3, 7, 12)
    println("numbers: $numbers")

    print("Positive numbers with lambda: ")
    printNumbersWithLambda(numbers)

    print("\nPositive numbers with anonymous function: ")
    printNumbersWithAnonymousFunction(numbers)


    println("\nTask 2")
    print("Selected movies: \n${selectMovies(movies).joinToString("\n")}")
}