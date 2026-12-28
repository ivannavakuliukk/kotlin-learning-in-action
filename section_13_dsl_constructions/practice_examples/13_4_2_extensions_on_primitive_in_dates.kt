package kotlin_in_action.section_13_dsl_constructions.practice_examples

import java.time.LocalDate
import java.time.Period

// 13.4.2 - Defining extensions on primitive types: Handling dates

/*
    Extension-властивості на примітивних типах дозволяють розширити мову під потреби DSL,
    щоб код читався як речення: 1.days.ago замість Period.ofDays(1) і LocalDate.now().minus(...).
    - Ланцюжок таких властивостей збирає вираз крок за кроком: число стає проміжком часу,
      а проміжок конкретною датою.
    - Приклад із практики: стандартна бібліотека Kotlin, де 5.days і 3.hours повертають Duration
      (kotlin.time.Duration).
*/

// Завдання 1: Оголосити extension-властивість для Int, яка перетворює число на проміжок часу в днях.
val Int.days: Period
    get() = Period.ofDays(this)


// Завдання 2: Оголосити extension-властивості для проміжку часу, які обчислюють дату раніше
// й пізніше за поточну, і скласти з них ланцюжок, що читається як речення.

// у extension властивості повинен бути get, бо вона не має backing field
// backing filed мають лише властивості класу
val Period.ago: LocalDate
    get() = LocalDate.now().minusDays(this.days.toLong())

val Period.fromNow: LocalDate
    get() = LocalDate.now().plusDays(this.days.toLong())

fun main() {
    println("Task 1")
    val period = 20.days
    println("Period: $period")

    println("\nTask 2")
    println("now: ${LocalDate.now()}")
    println("yesterday: ${1.days.ago}")
    println("tomorrow: ${1.days.fromNow}")
    println("$period ago: ${period.ago}")
    println("$period fromNow: ${period.fromNow}")
}