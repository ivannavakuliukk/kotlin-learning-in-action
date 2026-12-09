package kotlin_in_action.section_12_annotations_and_reflections.annotations

// 12.1.7 - Generic classes as annotation parameters

/*
    Анотації можуть приймати як параметри посилання на generic-класи.
    Для цього використовується star-проєкція (*), яка дозволяє передавати клас
    незалежно від конкретного аргументу його generic-параметра.
*/

// Завдання 1: Оголосити узагальнений інтерфейс ValueSerializer і анотацію CustomSerializer,
// яка приймає клас серіалізатора як параметр
// -> файл jkid/Annotations.kt.

// Завдання 2: Створити DateSerializer для LocalDate і застосувати його до моделі Event
// через @CustomSerializer
// -> файли jkid/Models.kt, jkid/ValueSerializers.kt.
