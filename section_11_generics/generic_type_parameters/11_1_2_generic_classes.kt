package kotlin_in_action.section_11_generics.generic_type_parameters

import kotlin_in_action.Employee
import kotlin_in_action.Product

// 11.1.2 - Generic classes are declared with the angle bracket syntax

/*
    Для оголошення generic-класу або інтерфейсу необхідно вказати один або декілька параметрів типу (type parameters)
     у кутових дужках після назви: class MyClass<T>.
    - Параметри типу можна використовувати у властивостях та методах класу.
    - При успадкуванні generic-класу або реалізації generic-інтерфейсу необхідно вказати аргументи типу (type arguments)
    для параметрів типу базового класу або інтерфейсу. Це можуть бути як конкретні типи, так і власні параметри типу класу-нащадка
*/

// Завдання 1: Реалізувати generic-клас стека з операціями
// додавання, видалення та перегляду елементів за принципом LIFO.
class Stack<T>{
    private val list = mutableListOf<T>()
    val size get() = list.size

    fun push(item: T) { list.add(item)}

    fun pop(): T? = list.removeLastOrNull()

    fun peek(): T? = list.lastOrNull()

    fun isEmpty() = list.isEmpty()

    fun clear() = list.clear()

}


// Завдання 2: Створити generic-інтерфейс репозиторію та дві
// його реалізації: з параметрами типу та конкретними типами
// для збереження, пошуку, оновлення й видалення об'єктів.
interface Repository<T, ID>{
    fun save(id: ID, entity: T)
    fun findById(id: ID): T?
    fun findAll(): List<T>
    fun deleteById(id: ID)
}

class InMemoryRepository<T, ID>: Repository<T, ID> {
    private val storage = mutableMapOf<ID, T>()
    override fun save(id: ID, entity: T) {
        storage[id] = entity
    }

    override fun findById(id: ID): T? {
        return storage[id]
    }

    override fun findAll(): List<T> {
        return storage.values.toList()
    }

    override fun deleteById(id: ID) {
        storage.remove(id)
    }

}

class EmployeeRepository: Repository<Employee, Int>{
    private val storage = mutableMapOf<Int, Employee>()
    override fun save(id: Int, entity: Employee) {
        storage[id] = entity
    }

    override fun findById(id: Int): Employee? {
        return storage[id]
    }

    override fun findAll(): List<Employee> {
        return storage.values.toList()
    }

    override fun deleteById(id: Int) {
        storage.remove(id)
    }

}

fun main() {
    println("Task 1")

    println("\n--- Integer Stack ---")
    val stack = Stack<Int>()

    println("Pushing: 10, 20, 30")
    stack.push(10)
    stack.push(20)
    stack.push(30)

    println("Stack size: ${stack.size}")
    println("Top element: ${stack.peek()}")
    println("Popped element: ${stack.pop()}")
    println("New top element: ${stack.peek()}")

    stack.clear()
    println("Is empty after clear: ${stack.isEmpty()}")

    println("\n--- String Stack ---")
    val stringStack = Stack<String>()

    println("Pushing: Kotlin, Java, Python")
    stringStack.push("Kotlin")
    stringStack.push("Java")
    stringStack.push("Python")

    println("Removing elements (LIFO):")
    while (!stringStack.isEmpty()) {
        println(stringStack.pop())
    }


    println("\nTask 2")

    println("\n--- InMemoryRepository ---")
    val repository = InMemoryRepository<Product, String>()

    repository.save("P1", Product("Laptop", 35000))
    repository.save("P2", Product("Mouse", 800))

    println("All products: ${repository.findAll()}")
    println("Product P1: ${repository.findById("P1")}")

    repository.deleteById("P1")
    println("After deleting P1: ${repository.findAll()}")

    println("\n--- EmployeeRepository ---")
    val employeeRepository = EmployeeRepository()

    employeeRepository.save(1, Employee("Anna", 25, 35000, "IT"))
    employeeRepository.save(2, Employee("Max", 30, 45000, "HR"))

    println("All employees: ${employeeRepository.findAll()}")
    println("Employee 2: ${employeeRepository.findById(2)}")

    employeeRepository.deleteById(2)
    println("After deleting employee 2: ${employeeRepository.findAll()}")
}