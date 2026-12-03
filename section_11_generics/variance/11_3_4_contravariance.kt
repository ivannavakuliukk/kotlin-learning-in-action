package kotlin_in_action.section_11_generics.variance

// 11.3.4 - Contravariance reverses the subtyping relation.

/*
    Контрваріантність — це механізм, протилежний коваріантності, який змінює напрямок відношення підтипізації між узагальненими типами.
    Якщо Coffee є підтипом Drink, то Taster<Drink> є підтипом Taster<Coffee>.
    Це дозволяє використовувати обробник загальнішого типу там, де очікується обробник конкретнішого типу.

    - У Kotlin позначається in, параметр T можна використовувати лише в in position (параметри функції)
    - Обидва механізми коваріантність та контрваріантність можна поєднувати в одному узагальненому типі.
*/

// Завдання 1: Реалізувати контрваріантний функціональний інтерфейс Taster<in T> для дегустації напоїв.
// Перевірити присвоєння між Taster<Drink>, Taster<Coffee> та Taster<Espresso>.
// Передати універсального дегустатора у функцію, яка очікує дегустатора конкретного типу напою.
open class Drink(val name: String)
open class Coffee(name: String) : Drink(name)
class Espresso : Coffee("Espresso")

fun interface Taster<in T> {
    fun taste(drink: T)
}

fun tasteAll(taster: Taster<Espresso>, drinks: List<Espresso>){
    for(drink in drinks){
        taster.taste(drink)
    }
}


// Завдання 2: Реалізувати функціональний інтерфейс Converter<in I, out O>,
// який приймає об'єкт одного типу та повертає інший.
// Перевірити сумісність різних типів конвертерів
open class Track(val title: String)
open class Song(title: String) : Track(title)
class Single(title: String) : Song(title)

fun interface Converter<in I, out O> {
    fun convert(input: I): O
}
fun runConverter(converter: Converter<Single, Track>, input: Single): Track = converter.convert(input)

fun main() {
    println("Task 1")
    var anyDrinkTaster: Taster<Drink> = Taster {it-> println("Tasting ${it.name}")}
    val coffeeTaster : Taster<Coffee> = anyDrinkTaster
//  Дане присвоєння не скомпілюється, бо Taster - контрваріантний інтерфейс:
//  Taster<Drink> є підтипом Taster<Coffee>, бо Coffee є підтипом Drink - дзеркальна підтипізація
//  Присвоєння змінної є можливе тільки якщо значення має тип який є підтипом типу змінної
//    anyDrinkTaster = coffeeTaster

    // Taster<Drink> приймається функцією, оскільки через конваріантність є підтипом Taster<Espresso>
    tasteAll(anyDrinkTaster, listOf(Espresso(), Espresso()))


    println("\nTask 2")
    val baseConverter: Converter<Track, Song> = Converter{track -> Song("Remix of ${track.title}") }
    // Присвоєння можливе: in - Track є підтипом Single, out - Song є підтипом Track
    val singleConverter: Converter<Single, Track> = baseConverter
    // Присвоєння не можливе, через вихідний параметр Song
//    val converter: Converter<Track, Single> = baseConverter

    println(runConverter(baseConverter, Single("Adele - Hello")).title)
}