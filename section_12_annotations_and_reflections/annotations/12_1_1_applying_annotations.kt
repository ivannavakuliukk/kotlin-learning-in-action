package kotlin_in_action.section_12_annotations_and_reflections.annotations

import kotlin_in_action.Employee
import kotlin_in_action.employees
import java.io.File
import java.io.IOException

// 12.1.1 - Applying annotations to mark declarations

/*
    Анотації — метадані, які додаються до оголошення (клас, функція, властивість, конструктор, параметр, змінна)
    і змінюють поведінку компілятора, IDE або інструментів, що читають код.
    - Синтаксис: @ + назва анотації, аргументи в круглих дужках.
    - Анотація @Deprecated(message, replaceWith, level) — позначає застарілий API.
      ReplaceWith("...") приймає рядок з кодом, який IDE підставить замість виклику (quick fix).
      Рівні: WARNING (перекреслення й попередження), ERROR (помилка компіляції),
      HIDDEN (оголошення приховане від компілятора, але вже скомпільований код продовжує працювати - бінарна сумісність).
    - Види аргументів анотацій: примітиви й рядки, enum-значення, посилання на клас (::class), інша анотація (без @ перед нею),
      масив (vararg для стандартних анотацій, наприклад @Suppress), const val
*/

// Завдання 1: Міграція API через @Deprecated.
// Створити нову функцію, стару позначити @Deprecated з ReplaceWith так, щоб IDE могла автоматично замінити виклик,
// і ще одну функцію з DeprecationLevel.ERROR.
fun printEmployees(list: List<Employee>, separator: String = "\n") {
    println(list.joinToString(separator) {
        "Employee: ${it.name}, age: ${it.age}, department: ${it.department}, salary: ${it.salary}"
    })
}

@Deprecated(
    message = "Use printEmployees: it lets you configure the separator.",
    replaceWith = ReplaceWith("printEmployees(list)")
)
fun printEmployeesWith(list: List<Employee>) {
    list.forEach {
        println("Employee: ${it.name}, age: ${it.age}, department: ${it.department}, salary: ${it.salary}")
    }
}

@Deprecated(
    message = "Removed from use: call printEmployees instead.",
    replaceWith = ReplaceWith("printEmployees(list)"),
    level = DeprecationLevel.ERROR
)
fun printEmployeesLegacy(list: List<Employee>) {
    printEmployees(list)
}


// Завдання 2: Різні види аргументів анотацій.
// Застосувати стандартні анотації так, щоб були аргументи: клас (::class), масив/vararg,
// інша анотація, const val та enum.

// 1. Аргумент як клас
// @Throws(IOException::class) додає `throws IOException` у байткод для Java-коду, що викликає функцію:
// у Java є checked exceptions, і без @Throws блок catch (IOException e) не скомпілюється, бо Java не бачить, що виняток можливий.
// У Kotlin checked exceptions немає, тому виклик без try/catch скомпілюється.
@Throws(IOException::class)
fun loadEmployees(path: String): List<Employee> {
    val file = File(path)
    if (!file.exists()) throw IOException("File not found: $path")
    return file.readLines().map { line ->
        val (name, age, salary, department) = line.split(",")
        Employee(name, age.toInt(), salary.toInt(), department)
    }
}

// 2. Масив / vararg: @Suppress приймає vararg names: String
@Suppress("UNCHECKED_CAST", "UNUSED_VARIABLE")
fun totalSalary(list: List<*>): Int {
    val debug = "total salary"              // UNUSED_VARIABLE
    val typed = list as List<Employee>      // UNCHECKED_CAST
    return typed.sumOf { it.salary }
}

// 3. Інша анотація як аргумент: ReplaceWith всередині @Deprecated.
// Перед вкладеною анотацією @ не ставиться, бо вона вже стоїть в позиції аргументу.
@Deprecated(
    message = "Use totalSalary instead",
    replaceWith = ReplaceWith("totalSalary(list)")
)
fun sumSalaries(list: List<*>): Int = totalSalary(list)

// 4. const val: значення має бути відоме на етапі компіляції
const val DEPRECATION_PREFIX = "Use "
const val NEW_NAME = "totalSalary"
const val DEPRECATION_MESSAGE = DEPRECATION_PREFIX + NEW_NAME   // конкатенація const val компілюється

@Deprecated(DEPRECATION_MESSAGE)
fun calcSalary(list: List<*>): Int = totalSalary(list)

// 5. Enum як аргумент: значення DeprecationLevel
@Deprecated(
    message = "Use totalSalary instead",
    level = DeprecationLevel.WARNING        // WARNING, ERROR або HIDDEN
)
fun oldSalary(list: List<*>): Int = totalSalary(list)


// Завдання 3: Анотації на різних оголошеннях.
// Застосувати @Deprecated до класу, властивості та другорядного конструктора (з DeprecationLevel.HIDDEN)
// і перевірити, як поводиться виклик прихованого конструктора.
@Deprecated("Use Product instead", replaceWith = ReplaceWith("Product"))
class Item(
    @Deprecated("Use title")
    val name: String,
    val price: Int
) {
    @Deprecated("Hidden", level = DeprecationLevel.HIDDEN)
    constructor(name: String) : this(name, 0)
}

fun main() {
    println("Task 1")
    println("Task 1")
    printEmployeesWith(employees)        // попередження: перекреслена назва
//    printEmployeesLegacy(employees)   // помилка компіляції

    println("\nTask 3")
    val item = Item("Coffee", 25)
//    val item2 = Item("Coffee") // помилка компіляції - constructor is deprecated
}