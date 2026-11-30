package kotlin_in_action.section_10_higher_order_functions.returning_from_lambdas

import kotlin_in_action.Employee
import kotlin_in_action.Product

// 10.3.2 — Returning from lambdas: return with label

/*
    Local return (локальне повернення) — завершення поточного виклику лямбди без завершення зовнішньої функції.
    Для цього використовується return із міткою (return@label). Існують два види міток:
    - Implicit label (неявна мітка) — автоматично визначається назвою функції, якій передається лямбда, наприклад return@forEach.
    - Explicit label (явна мітка) — задається вручну перед лямбдою (label@). Особливо корисна у вкладених лямбдах.
    На відміну від non-local return, локальне повернення доступне як в inline, так і в non-inline лямбдах.

    * Labeled this expression (this@label) — дозволяє явно звернутися до потрібного receiver, коли доступно декілька об'єктів this.
*/

// Завдання 1: Написати функцію, яка виводить додатні числа зі списку,
// пропускаючи решту за допомогою return@forEach.
fun printPositiveNumbers(numbers: List<Int>){
    numbers.forEach{
        if(it<=0) return@forEach
        print("$it ")
    }
    println("Completed")
}

// Завдання 2: Реалізувати функцію для обходу вкладених списків,
// пропускаючи порожні списки та від’ємні числа через явні мітки
fun printPositiveNumbersNested(numbers: List<List<Int>>){
    numbers.forEach outer@{
        if(it.isEmpty()) return@outer
        it.forEach inner@{ number ->
            if(number<=0) return@inner
            print("$number ")
        }
    }
    println("Completed")
}

// Завдання 3: Написати функцію, яка виводить ім’я працівника та назву
// товару, використовуючи вкладені with та labeled this.
fun printEmployeeAndProduct(employee: Employee, product: Product){
    with(employee) employee@{
        with (product){
            println("${this@employee.name} -> ${this.name}")
        }
    }
}

fun main() {
    println("Task 1")
    val numbers = List(15){(-20 .. 20).random()}
    println("Numbers: $numbers")
    print("Positive numbers: ")
    printPositiveNumbers(numbers)

    println("\nTask 2")
    val nestedNumbers = List(3){
        List(5){(-10.. 10).random()}
    }
    println("NestedNumbers: $nestedNumbers")
    print("Positive numbers: ")
    printPositiveNumbersNested(nestedNumbers)

    println("\nTask 3")
    printEmployeeAndProduct(
        Employee("Max", 25, 1000, ""),
        Product("Coffee", 25)
    )
}