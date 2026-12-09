package kotlin_in_action.section_12_annotations_and_reflections.annotations

// 12.1.6 - Passing classes as annotation parameters to further control behaviour

/*
     Анотація може приймати посилання на клас як параметр: annotation class DeserializeInterface(val targetClass: KClass<out Any>).
    - KClass — тип Kotlin для посилання на клас під час виконання програми. Це аналог java.lang.Class у Java.
    - Посилання на клас передається через ::class, наприклад CompanyImpl::class.
    - Типовий сценарій: властивість має тип інтерфейсу, а анотація вказує, який клас створювати замість нього.
*/

// Завдання 1: Оголосити анотацію DeserializeInterface з параметром targetClass: KClass<out Any>
// -> файл jkid/Annotations.kt.

// Завдання 2: Застосувати її до моделі Worker, де company має тип інтерфейсу Company
// -> файл jkid/Models.kt.

// Завдання 3: Пояснити, чому в параметрі потрібен out.
