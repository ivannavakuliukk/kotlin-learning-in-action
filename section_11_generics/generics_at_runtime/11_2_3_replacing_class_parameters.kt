package kotlin_in_action.section_11_generics.generics_at_runtime

import java.util.ServiceLoader

// 11.2.3 — Avoiding java.lang.Class parameters by replacing class references with reified type parameters

/*
    Використання reified дозволяє замінити явне передавання параметра Class<T> аргументом типу, отримуючи посилання
    на клас через T::class.java або T::class.
    Це особливо корисно при створенні функцій-обгорток для Java API, оскільки спрощує синтаксис виклику без зміни функціональності.

    * ServiceLoader — стандартний механізм Java для динамічного пошуку та завантаження зареєстрованих реалізацій інтерфейсу
     або абстрактного класу під час виконання програми. Дозволяє додавати нові реалізації без зміни коду, який їх використовує.
     Реєстрація реалізацій у classpath здійснюється через конфігураційні файли в resources/META-INF/services.
*/

// Завдання 1: Реалізувати динамічне завантаження сервісів за допомогою ServiceLoader.
// Створити функцію-обгортку з reified для заміни параметра Class<T> аргументом типу
// та порівняти обидва способи виклику.
interface NotificationService{
    fun send(message: String)
}

class SmsService: NotificationService{
    override fun send(message: String) {
        println("sms: $message")
    }
}

class EmailService: NotificationService{
    override fun send(message: String) {
        println("email: $message")
    }
}

inline fun <reified T: Any> loadServices(): ServiceLoader<T> {
    return ServiceLoader.load(T::class.java)
}

fun main() {
    println("Task 1")
    println("With standart syntax:")
    val serviceImpl = ServiceLoader.load(NotificationService::class.java)
    serviceImpl.forEach {
        println(it.javaClass.simpleName)
        it.send("Hello world")
    }

    println("\nWith reified inline syntax:")
    val serviceImpl2 = loadServices<NotificationService>()
    serviceImpl2.forEach {
        println(it.javaClass.simpleName)
        it.send("Hello world")
    }

}