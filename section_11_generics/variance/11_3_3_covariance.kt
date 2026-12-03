package kotlin_in_action.section_11_generics.variance

// 11.3.3 - Covariance preserves the subtyping relation

/*
    Коваріантність дозволяє зберігати відношення підтипізації між узагальненими типами: якщо Dog є підтипом Animal,
    то Herd<Dog> може бути підтипом Herd<Animal>. За замовчуванням generic класи інваріантні - не має відношення підтипізації.
    - У Kotlin коваріантність позначається ключовим словом out. Тип T можна використовувати в out position (як return type),
    але не можна приймати як аргумент публічних методів (in position).
    - List<out T> — коваріантний, тому List<Dog> можна передати замість List<Animal>.
    - MutableList<T> — інваріантний, тому MutableList<Dog> не можна передати замість MutableList<Animal>.
     Інакше функція могла б додати кота до списку собак - типобезпечність.
*/

// Завдання 1: Реалізувати узагальнений клас Herd<out T : Animal>, який зберігає список тварин,
// повертає його та дозволяє годувати всіх тварин. Перевірити присвоєння Herd<Dog> змінній типу Herd<Animal>
// та доступні операції після цього.

open class Animal(val name: String){
    fun feed(){
        println("Animal $name is feeding")
    }
}

class Dog(name: String) : Animal(name){
    fun takeForAWalk(){
        println("Dog $name is taken for a walk")
    }
}

class Cat(name: String) : Animal(name){
    fun cleanLitter(){
        println("Litter by cat $name is cleared")
    }
}

class Herd<out T:Animal>(private val animals: List<T>) {
    fun getAnimals(): List<T> = animals
    fun feedAll(){
        animals.forEach { animal ->
            animal.feed()
        }
    }

}

// Завдання 2: Реалізувати функцію, яка приймає List<Animal>, та перевірити сумісність зі списками Dog і Cat.
// Повторити експеримент із MutableList<Animal>. Порівняти результати та пояснити різницю.

// Список є конваріантним generic типом List<out E>. Хоч очікується Animal - можна передати його підтип
fun printAnimals(animals: List<Animal>) {
    animals.forEach { println("Animal ${it.name}") }
}

// Змінний список є інваріантним - відношення підтипізації не зберігається - не можна передати підтип Animal
//fun printAnimals(animals: MutableList<Animal>) {
//    animals.forEach { println("Animal ${it.name}") }
//}

fun main() {
    println("Task 1")
    val animalList = listOf(Animal("Bob"))
    val dogList: List<Dog> = listOf(Dog("Max"), Dog("Henry"), Dog("Rex"))
    val catList: List<Cat> = listOf(Cat("Lory"), Cat("Moonshine"))

    var animalHerd: Herd<Animal> = Herd(animalList)
    val dogHerd : Herd<Dog> = Herd(dogList)

    animalHerd = dogHerd
    val animals = animalHerd.getAnimals()
    animalHerd.feedAll()

    println()
    animals.forEach{ animal ->
        animal.takeForAWalk()
    }


    println("\nTask 2")

    print("Animals: ")
    printAnimals(animalList)
    print("Dogs: ")
    printAnimals(dogList)
    print("Cats: ")
    printAnimals(catList)

    // Не спрацює
//    val dogs: MutableList<Dog> = mutableListOf(Dog("Max"))
//    printAnimals(dogs)
}