package kotlin_in_action.section_13_dsl_constructions.from_apis_to_dsls

import kotlin_in_action.employees
import kotlin_in_action.products
import kotlin_in_action.section_13_dsl_constructions.saveAndPrintLink
import kotlinx.html.body
import kotlinx.html.h1
import kotlinx.html.head
import kotlinx.html.html
import kotlinx.html.id
import kotlinx.html.li
import kotlinx.html.stream.createHTML
import kotlinx.html.table
import kotlinx.html.td
import kotlinx.html.title
import kotlinx.html.tr
import kotlinx.html.ul
import java.io.File


// 13.1 - From APIs to DSLs: creating expressive custom code structure
// 13.1.4 - Building HTML with an internal DSL

/*
    DSL (domain-specific language) — мова, створена для однієї конкретної задачі (SQL для запитів, HTML для розмітки).
    На відміну від мов загального використання (Kotlin, Java), які підходять для будь-яких програм, DSL описує лише свою
    предметну область, тому записується коротше й читається як опис того, що потрібно отримати (декларативний підхід).

    Внутрішній (internal) DSL — DSL, написаний усередині мови загального використання. Окремого синтаксису й парсера немає:
    це звичайні функції й лямбди, підібрані так, щоб код виглядав як окрема мова. Зовнішній DSL має власний синтаксис і парсер.

    Чому Kotlin підходить для внутрішніх DSL:
    - лямбди з receiver (T.() -> Unit) задають контекст блоку без повторення об'єкта;
    - лямбду, яка є останнім параметром, можна писати поза дужками;
    - extension-функції, infix-функції й перевантаження операторів дозволяють додавати зручний синтаксис до наявних типів;
    - статична типізація: компілятор перевіряє назви, типи й структуру, а IDE підказує лише доречні елементи.

    Як відрізнити DSL від звичайного API:
    - у звичайному API виклики окремі й незалежні, об'єкт доводиться вказувати щоразу;
    - у DSL контекст задається один раз, структура коду повторює структуру результату
      (вкладені блоки) або виклики читаються як речення (ланцюжки);
    - у DSL звичайний код (цикли, умови) вільно змішується з його викликами.

    DSL у завданнях — kotlinx.html, внутрішній DSL для опису HTML.
*/

// Завдання 1: Створити просту HTML-таблицю з одним рядком і коміркою через createHTML().table.
fun createSimpleTable(): String{
    return createHTML()
        .table {
            tr{
                td {+ "cell" } // оператор unary plus перевантажений для тегів
            }
        }
}

// Завдання 2: Створити HTML-таблицю з даних employees (рядок на кожного працівника), використавши цикл усередині DSL.
fun createEmployeeTable(): String{
    // приклад показує, що звичайний котлін-код (цикли, умови) вільно змішується з викликами dsl
    return createHTML()
        .table {
            employees.forEach { employee ->
                tr{
                    td{ + employee.name }
                    td{ + employee.age.toString() }
                }
            }
        }
}

// Завдання 3: Створити HTML-сторінку з заголовком і списком products, задавши заголовку атрибут id.
fun createProductPage(): String{
    return createHTML().html{
        head{
            title { +"Products" }
        }
        body {
            h1 {
                id = "header"
                +"Products"
            }
            ul {
                products.forEach { product ->
                    li { + "${product.name} - ${product.price} грн." }
                }
            }
        }
    }
}

fun main() {
    println("Task 1")
    println(createSimpleTable())

    println("\nTask 2")
    println(createEmployeeTable())
    saveAndPrintLink(createEmployeeTable(), "src/kotlin_in_action/section_13_dsl_constructions/from_apis_to_dsls/employees_table.html")

    println("\nTask 3")
    println(createProductPage())
    saveAndPrintLink(createProductPage(), "src/kotlin_in_action/section_13_dsl_constructions/from_apis_to_dsls/product_page.html")
}