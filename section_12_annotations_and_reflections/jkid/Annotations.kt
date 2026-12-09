package kotlin_in_action.section_12_annotations_and_reflections.jkid

import kotlin.reflect.KClass

// Анотація на властивості - "не включати це поле в json"
@Target(AnnotationTarget.PROPERTY)
annotation class JsonExclude

// Анотація на властивості: "у JSON назви це поле інакше"
@Target(AnnotationTarget.PROPERTY)
annotation class JsonName(val name: String)

// Анотація на властивості з типом інтерфейсу.
// Потрібна, бо об'єкт інтерфейсу створити не можна, тож треба вказати конкретну реалізацію.
@Target(AnnotationTarget.PROPERTY)
annotation class DeserializeInterface(val targetClass: KClass<out Any>)

// Інтерфейс серіалізатора - правила перетворення значення типу T у JSON і назад.
// Потрібен для типів, які бібліотека не вміє серіалізувати сама (наприклад, LocalDate).
interface ValueSerializer<T>{
    fun toJson(value: T): Any?
    fun fromJson(jsonValue: Any?): T
}

// Анотація вказує, який серіалізатор використати для властивості.
// Бібліотека прочитає її й викличе потрібний ValueSerializer замість стандартної поведінки.
@Target(AnnotationTarget.PROPERTY)
annotation class CustomSerializer(
    val serializerClass: KClass<out ValueSerializer<*>>
)