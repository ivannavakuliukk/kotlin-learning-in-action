package kotlin_in_action.section_11_generics.generics_at_runtime

import kotlin_in_action.Employee
import java.util.logging.Logger

// 11.2.4 - Declaring accessors with reified type parameter

/*
    Модифікатор reified можна використовувати не лише в inline-функціях, а й в inline-accessors generic extension properties.
    Аргумент типу визначається за типом receiver, а тіло accessor вбудовується в місце звернення до властивості.
*/

// Завдання 1: Реалізувати універсальну extension property
// з reified-параметром для отримання логера за типом receiver.
inline val <reified T: Any> T.logger : Logger
    get(){
        val className = T::class.java.name
        return Logger.getLogger(className)
    }

fun main() {
    println("Task 1")
    val employee = Employee("John Doe", 23, 1000, "Sales")
    employee.logger.info("Employee data processed")
    println(employee.logger.name)
}