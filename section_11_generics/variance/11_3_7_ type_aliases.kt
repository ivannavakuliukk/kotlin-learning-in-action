package kotlin_in_action.section_11_generics.variance

import kotlin_in_action.section_3_functions.joinToString

// 11.3.7 - Type aliases

/*
    typealias дозволяє створювати альтернативні назви для існуючих типів, щоб зробити код коротшим і зрозумілішим.
    Можна використовувати для:
    - складних generic-типів;
    - функціональних типів;
    - вкладених типів та інших типів.
    typealias не створює нового типу, а лише надає іншу назву вже існуючому.
*/

// Завдання 1: Використати typealias для скорочення складних типів
// Реалізувати обробку замовлень клієнтів із фільтрацією та передаванням
// результатів через функцію-обробник.
data class Order(val id: Int, val total: Double)

typealias OrdersByCustomer = Map<String, MutableList<Order>>
typealias ResultHandler = (String, List<Order>) -> Unit
typealias OrderFilter = (Order) -> Boolean

fun processOrders(
    data: OrdersByCustomer,
    filter: OrderFilter,
    onResult: ResultHandler,
) {
    data.forEach { (customer, orders) ->
        onResult(customer, orders.filter(filter))
    }
}

fun main() {
    println("Task 1")
    val ordersByCustomer: OrdersByCustomer = mutableMapOf(
        "Olena" to mutableListOf(Order(1, 250.0), Order(2, 90.0)),
        "Ivan" to mutableListOf(Order(3, 400.0))
    )

    processOrders(
        ordersByCustomer,
        { it.total > 100.0 },
        { customer, orders -> println("$customer: ${orders.joinToString(", ", prefix = "[", postfix = "]")}") },
    )
}