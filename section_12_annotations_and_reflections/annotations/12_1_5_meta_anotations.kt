package kotlin_in_action.section_12_annotations_and_reflections.annotations

import kotlin_in_action.section_12_annotations_and_reflections.jkid.JsonExclude
import java.time.LocalTime

// 12.1.5 - Meta-annotations: Controlling how an annotation is processed

/*
    Мета-анотація — анотація, яку ставлять на інші анотації, щоб керувати тим, як вони працюють.
    - мета-анотація @Target — вказує, до яких елементів можна застосовувати анотацію (клас, функція, властивість тощо).
      Якщо @Target не вказано, анотацію можна ставити на будь-яке оголошення.
    - Власну мета-анотацію оголошують з @Target(AnnotationTarget.ANNOTATION_CLASS), тоді її можна ставити лише на інші анотації.
    - мета-анотація @Retention — визначає, чи зберігається анотація в байткоді та чи доступна під час роботи програми.
      У Java за замовчуванням RetentionPolicy.CLASS: анотація потрапляє в .class-файл, але під час роботи програми через рефлексію її не видно.
      У Kotlin за замовчуванням RUNTIME: анотація доступна й під час роботи програми.
*/

// Завдання 1: Обмежити застосування анотацій JsonExclude і JsonName лише властивостями.
// Перевірити чи анотація застосується до класу
// -> файл jkid/Annotations.kt.

// не компілюється - оскільки @Target анотацією дозволено застосовувати лише до елементу property
//@JsonExclude
class Example(
    @JsonExclude // застосовано до property - компілюється
    val value: Int
)

// Завдання 2: Оголосити власну мета-анотацію Marker і застосувати її до іншої анотації Loggable.
// Перевірити чи застосується до функції
@Target(AnnotationTarget.ANNOTATION_CLASS)
annotation class Marker

@Marker
@Target(AnnotationTarget.FUNCTION)
annotation class Loggable

//@Marker // не компілюється - бо це мета-анотація, яка застосовується лише до інших анотацій
@Loggable
fun printTime(){
    println(LocalTime.now().toString())
}
