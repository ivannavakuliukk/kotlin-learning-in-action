package kotlin_in_action.section_13_dsl_constructions.invoke_convention

// 13.3.2 - The invoke convention in DSLs: Declaring dependencies in Gradle

/*
    Block nesting with the invoke convention — часто використовуваний патерн у DSL.
    Завдяки оголошенню operator fun invoke з параметром, який приймає лямбду з receiver,
    об'єкт можна налаштовувати двома способами: класичним викликом методів
    (dependencies.implementation("lib")) або блоком (dependencies { implementation("lib") }).
    Приклад — блок dependencies у Gradle Kotlin DSL.
*/

// Завдання 1: Створити клас налаштувань, яким можна користуватись у двох стилях: окремими викликами методів
// і вкладеним блоком через operator fun invoke.
class AppSettings{
    private var name: String? = null
    private var port: Int? = null
    private val features = mutableListOf<String>()

    fun name(value: String) {
        this.name = value
    }

    fun port(value: Int) {
        this.port = value
    }

    fun feature(value: String) {
        this.features.add(value)
    }

    operator fun invoke(body: AppSettings.() -> Unit) {
        body()
    }

    fun show(){
        println("name: ${this.name} port: ${this.port} features: ${this.features.joinToString()}")
    }
}

// Завдання 2: Створити спрощений аналог блоку залежностей Gradle, що підтримує обидва стилі.
class DependencyHandler{
    val implementations = mutableListOf<String>()
    val testImplementations = mutableListOf<String>()

    fun implementation(coordinate: String) {
        implementations.add(coordinate)
    }

    fun testImplementation(coordinate: String) {
        testImplementations.add(coordinate)
    }

    operator fun invoke(body: DependencyHandler.() -> Unit) {
        body()
    }

}

fun main() {
    println("Task 1")
    val settings = AppSettings()

    settings.name("SimpleApp")
    settings.port(1234)
    settings.feature("Notification")
    settings.feature("Light Theme")
    settings.show()

    settings{
        name("SimpleAppV2")
        port(1235)
        feature("Location")
        feature("Bold Font")
    }
    settings.show()


    println("\nTask 2")
    val dependencies = DependencyHandler()
    //такий синтакс доречно використовувати для налаштування однієї конфігурації
    dependencies.implementation("org.jetbrains.kotlin:kotlin-stdlib")

    // nested block синтакс доречно використовувати для налаштування декількох конфігурацій
    dependencies{
        implementation("com.squareup.retrofit2:retrofit:2.11.0")
        testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    }

}