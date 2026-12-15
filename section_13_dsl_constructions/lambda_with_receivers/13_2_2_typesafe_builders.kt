package kotlin_in_action.section_13_dsl_constructions.lambda_with_receivers

import kotlin_in_action.employees
import kotlin_in_action.section_13_dsl_constructions.saveAndPrintLink

// 13.2.2 - Using lambda with receivers in HTML builders

/*
    Type-safe builders — це спосіб створення DSL, у якому структура та допустимі операції визначаються типами,
    а їхня коректність перевіряється компілятором.
    - Основою є lambdas with receiver (T.() -> Unit), які дозволяють виконувати блоки коду в контексті певного об'єкта.
    - Кожен рівень DSL може мати власний receiver type та набір доступних методів. Завдяки цьому можна обмежити допустиму
     структуру створюваних об'єктів.
    - мета-анотація @DslMarker обмежує НЕЯВНИЙ доступ до зовнішніх receiver того самого DSL, щоб уникнути випадкового
      виклику методів не того рівня.

    Type-safe builders використовуються для створення виразних DSL,
    наприклад HTML-розмітки, конфігурацій Gradle та UI в Jetpack Compose.
*/

// Завдання 1: Написати власний типобезпечний HTML-білдер на лямбдах з receiver: теги як класи,
// вкладені функції, текст через unaryPlus, рекурсивний вивід з відступами. Захистити його через @DslMarker.
@DslMarker
annotation class HtmlTagMarker

@HtmlTagMarker
open class Tag (val name: String) {
    private val children: MutableList<Tag> = mutableListOf()

    protected fun <T: Tag> doInit(child: T, init: T.() -> Unit): Unit{
        child.init()
        children.add(child)
    }

    private fun render(builder: StringBuilder, indent: String= ""): StringBuilder {
        return builder.apply {
            append(indent)
            append("<$name>")

            if(this@Tag is TD) append("\n$indent\t${this@Tag.text}")
            append("\n")
            children.forEach { child ->
                child.render(builder, indent + "\t")
            }
            append(indent)
            append("</$name>")
            append("\n")
        }
    }

    override fun toString(): String {
        val stringBuilder = StringBuilder()
        return render(stringBuilder).toString()
    }

}

fun table(init: TABLE.() -> Unit) = TABLE().apply(init)

class TABLE: Tag("table"){
    fun tr(init: TR.() -> Unit){
        doInit(TR(), init)
    }
}

class TR: Tag("tr"){
    fun td(init: TD.()-> Unit) {
        doInit(TD(), init)
    }
}

class TD : Tag("td") {
    var text = ""
    operator fun String.unaryPlus() {
        text = this
    }
}

fun createTable(): String =
    table {
        tr{
            td{
                +"item"
            }
        }
    }.toString()


// Завдання 2: Побудувати за допомогою білдера таблицю з employees (цикл усередині DSL)
// і перевірити, що неявний виклик функції зовнішнього рівня заборонений.
fun createEmployeesTable(): String =
    table{
        employees.forEach { employee ->
            tr{
                td{+ employee.name}
                td{+ employee.age.toString()}
//                tr{} // неможливо викликати без явного вказування receiver - this@table tr{}
            }
        }
    }.toString()

fun main() {
    println("Task 1")
    println(createTable())

    println("\nTask 2")
    println(createEmployeesTable())
    saveAndPrintLink(createEmployeesTable(), "src/kotlin_in_action/section_13_dsl_constructions/lambda_with_receivers/employees_table.html")
}