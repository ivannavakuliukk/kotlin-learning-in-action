package kotlin_in_action.section_13_dsl_constructions.lambda_with_receivers

import kotlin_in_action.employees
import kotlin_in_action.Employee

// 13.2.1 - Lambda with receivers and extension function types

/*
    Лямбда з receiver — лямбда, яка виконується в контексті певного об'єкта. Це основа внутрішніх DSL у Kotlin.

    - Extension function type (T.() -> R) — функціональний тип, який описує функцію з receiver
      (lambda with receiver або extension функція).
      T — receiver type, тобто тип об'єкта, який буде використовуватися як receiver.
      Receiver object — конкретний екземпляр цього типу, на якому викликається функція.
    - Лямбда з receiver має такий функціональний тип. Коли передається конкретний receiver object, він стає неявним
      this усередині лямбди.
    - Лямбду з receiver можна викликати як функцію з receiver (obj.lambda()) або як звичайну функцію, передавши receiver
      першим аргументом (lambda(obj)).

    Типовий шаблон: функція приймає лямбду з receiver, виконує її в контексті певного об'єкта й за потреби повертає
    результат. Так працюють стандартні функції apply, with і buildString.
*/

// Завдання 1: Створити власний білдер і функцію, яка приймає лямбду з receiver, виконує її на білдері
// та повертає результат. Скласти за її допомогою звіт по employees.
class ReportBuilder{
    private val lines = mutableListOf<String>()

    fun line(line: String){
        lines.add(line)
    }

    fun build(): String{
        return lines.joinToString("\n")
    }
}

fun report(init: ReportBuilder.() -> Unit): String {
    val builder = ReportBuilder()
    builder.init()
    return builder.build()
}

// Завдання 2: Оголосити змінну типу функції-розширення і викликати її двома способами.
// Передати її як умову у власну функцію-розширення для списку працівників.
val isHighPaid: Employee.() -> Boolean = {
    salary > 50000
}

fun List<Employee>.selectBy(condition: Employee.() -> Boolean): List<Employee>{
    return filter { employee -> employee.condition() }
}

fun main() {
    println("Task 1")
    val report = report{
        line("Employees report")
        employees.forEach {
            line("${it.name}, ${it.age}, ${it.salary}, ${it.department}")
        }
        line("Total employees amount: ${employees.size}")
    }
    println(report)

    println("\nTask 2")
    val employee = Employee(
        "Ivan", 23, 56000, "Sales"
    )
    println(employee.isHighPaid())
    println(isHighPaid(employee))

    println("High paid employees: ${employees.selectBy (isHighPaid)}")
    println("Young employees: ${employees.selectBy { 
        age <= 25
    }}")
}