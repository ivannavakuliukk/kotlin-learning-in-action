package kotlin_in_action.section_12_annotations_and_reflections.reflections

import kotlin_in_action.section_12_annotations_and_reflections.jkid.Position
import kotlin_in_action.section_12_annotations_and_reflections.jkid.Vacancy
import kotlin_in_action.section_12_annotations_and_reflections.jkid.serialization.serialize

// 12.2.2 - Implementing object serialization using reflection

/*
    Reflection можна використовувати для реалізації серіалізації об'єктів —
    перетворення їхнього стану у формат, який можна зберегти або передати, наприклад JSON.

    За допомогою Reflection можна:
    - Отримати список властивостей об'єкта(KClass.memberProperties), їхні назви(name) та значення(get(object)).
    - На основі отриманих назв і значень сформувати рядок у потрібному форматі.
    - Значення записувати залежно від типу (числа, рядки, списки), а вкладені об'єкти
      серіалізувати рекурсивно тим самим кодом.

    Таким чином, серіалізатор може автоматично обробляти різні класи,
    не знаючи заздалегідь їхньої структури.
*/

// Завдання 1: Реалізувати базову серіалізацію об'єкта в JSON без анотацій: отримати властивості
// через memberProperties і записати їхні назви та значення (null, числа, Boolean, String
// з екрануванням спецсимволів). Перевірити на моделі Position.
// -> файл jkid/serialization/Serializer.kt

// Завдання 2: Розширити серіалізацію списками й вкладеними об'єктами, використавши рекурсію.
// Перевірити на моделі Vacancy.
// -> файл jkid/serialization/Serializer.kt

fun main() {
    println("Serialization v1 (basic, without annotations)")

    println("\nTest 1: primitives and string escaping")
    val position = Position(
        title = "Android \"senior\"\ndeveloper",
        requiredExperienceYears = 2,
        isEducationRequired = true,
    )
    println("position object: $position")
    println("serialized json position: ${serialize(position)}")

    println("\nTest 2: nested object and lists")
    val vacancy = Vacancy(
        title = "Mobile team",
        position = Position("Android developer", 2, true),
        skills = listOf("Kotlin", "Compose", "\"Hilt\""),
        relatedPositions = listOf(
            Position("iOS developer", 2, true),
            Position("QA engineer", 1, false),
        ),
    )
    println("vacancy: $vacancy")
    println("serialized json vacancy: " + serialize(vacancy))
}