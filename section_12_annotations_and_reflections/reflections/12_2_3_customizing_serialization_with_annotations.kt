package kotlin_in_action.section_12_annotations_and_reflections.reflections

import kotlin_in_action.section_12_annotations_and_reflections.jkid.Event
import kotlin_in_action.section_12_annotations_and_reflections.jkid.Person
import kotlin_in_action.section_12_annotations_and_reflections.jkid.Team
import kotlin_in_action.section_12_annotations_and_reflections.jkid.serialization.serialize
import java.time.LocalDate

// 12.2.3 - Customizing serialization with annotations

/*
    За допомогою Reflection серіалізацію можна налаштовувати анотаціями, які стоять на властивостях класу.

    - KAnnotatedElement — інтерфейс елемента, на якому можуть стояти анотації. Його наслідують KClass і KCallable.
    - annotations — властивість зі списком усіх анотацій елемента, доступних під час виконання.
    - findAnnotation<T>() — extension-функція, яка повертає анотацію типу T або null, якщо її немає.
    - Параметри анотації читаються як звичайні властивості (наприклад, jsonName.name).

    Серіалізатор перевіряє анотації кожної властивості й відповідно може змінювати поведінку. Наприклад:
    пропускати властивості з певною анотацією, брати нову назву для властивості з анотацією, перетворювати
    значення власним сералізатором, клас якого вказаний в анотації
*/

// Завдання 1: Врахувати в серіалізації анотації @JsonExclude і @JsonName: пропускати позначені
// властивості й підставляти назву з анотації. Перевірити на моделі Person
// (email має зникнути, name має стати full_name).
// -> файл jkid/serialization/Serializer.kt

// Завдання 2: Врахувати анотацію @CustomSerializer: перетворювати значення властивості
// серіалізатором, клас якого вказано в анотації. Перевірити на моделі Event (дата має стати рядком).
// -> файл jkid/serialization/Serializer.kt

// Завдання 3: Переконатися, що анотації працюють і для вкладених об'єктів та списків.
// Перевірити на моделі Team зі списком Person (у кожному елементі email відсутній, name названо full_name).

fun main() {
    println("Test 1. JsonExclude and JsonName annotations")
    val person = Person(
        name = "Ivanna",
        age = 23,
        email = "ivanna@gmail.com",
    )
    println("person object: $person")
    println("serialized json person ${serialize(person)}")

    println("\nTest 2. CustomSerializer annotation")
    val event = Event("Conference", LocalDate.of(2026, 12, 10))
    println("event object: $event")
    println("serialized json event ${serialize(event)}")

    println("\nTest 3. Nested objects with annotations")
    val team = Team(
        title = "Android",
        members = listOf(
            Person("Bob", 22, "bob@gmail.com"),
            Person("Alice", 33, "alice@gmail.com")
        )
    )
    println("team object: $team")
    println("serialized json team ${serialize(team)}")
}