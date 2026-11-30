package kotlin_in_action.section_10_higher_order_functions.returning_from_lambdas

import kotlin_in_action.Employee
import kotlin_in_action.Product
import kotlin_in_action.employees

// 10.3.1 — Return statements in lambdas: returning from an enclosing function

/*
    Non-local return (нелокальне повернення) — використання return усередині лямбди для завершення зовнішньої функції
    (enclosing function), а не лише самої лямбди. Таке повернення можливе, якщо лямбда передається в inline-функцію,
    а її параметр не позначений модифікатором noinline або crossinline.
    Non-local return дозволяє завершити зовнішню функцію навіть із декількох вкладених inline-лямбд.

    * crossinline — модифікатор параметра inline-функції, який забороняє non-local return,
     але зберігає можливість інлайнінгу лямбди
*/

// Завдання 1 (з класом Employee) : Реалізувати валідацію працівників через forEach,
// використовуючи non-local return при виявленні помилки.
fun validateEmployees(employees: List<Employee>): Boolean {
    employees.forEach {employee ->
        when {
            employee.name.isBlank() -> {
                println("${employee.name}: Employee name is blank")
                return false
            }
            employee.department.isBlank() -> {
                println("${employee.name}: Department is blank")
                return false
            }
            employee.age < 18 -> {
                println("${employee.name}: Employee age is too small")
                return false
            }
            employee.salary <= 0 -> {
                println("${employee.name}: Employee salary is too small")
                return false
            }
        }
    }
    return true
}

// Завдання 2 (з класом Product): Реалізувати пошук товару за назвою через вкладені forEach,
// використовуючи non-local return для повернення знайденого товару.
fun findProduct(
    catalog: Map<String, List<Product>>,
    productName: String
): Product?{
    catalog.forEach { (categoryName, products) ->
        products.forEach { product ->
            if (product.name.equals(productName, ignoreCase = true)) {
                println("$productName found in $categoryName category")
                return product
            }
        }
    }
    return null
}

fun main() {
    println("Task 1")
    val employeesUpdated = employees
        .toMutableList()
    employeesUpdated.add(Employee("Max", 24, 38000, ""))
    println("Employees list validation success: " + validateEmployees(employees))
    println("Updated employees list validation success: " + validateEmployees(employeesUpdated))

    println("\nTask 2")
    val catalog = mapOf(
        "Fruits" to listOf(Product("Orange", 10), Product("Pineapple", 20)),
        "Beverages" to listOf(Product("Still water", 5), Product("Coffee", 10))
    )
    findProduct(catalog, "Still water")
    println(findProduct(catalog, "Chocolate"))
}