package kotlin_in_action.section_12_annotations_and_reflections.jkid.serialization

import kotlin_in_action.section_12_annotations_and_reflections.jkid.CustomSerializer
import kotlin_in_action.section_12_annotations_and_reflections.jkid.JsonExclude
import kotlin_in_action.section_12_annotations_and_reflections.jkid.JsonName
import kotlin_in_action.section_12_annotations_and_reflections.jkid.ValueSerializer
import kotlin_in_action.section_12_annotations_and_reflections.jkid.joinToStringBuilder
import kotlin.reflect.KClass
import kotlin.reflect.KProperty
import kotlin.reflect.KProperty1
import kotlin.reflect.full.createInstance
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties

// Точка входу: збирає JSON-рядок для будь-якого об'єкта.
fun serialize(obj: Any): String = buildString {serializeObject(obj)}

// Версія з анотаціями: пропускає властивості з @JsonExclude, решту передає в serializeProperty.
private fun StringBuilder.serializeObject(obj: Any){
    (obj::class as KClass<Any>)
        .memberProperties
        .filter { it.findAnnotation<JsonExclude>() == null }
        .joinToStringBuilder(this, prefix = "{", postfix = "}"){
            serializeProperty(it, obj)
        }
}

// Перша версія - без врахування анотацій
// Серіалізує об'єкт: через рефлексію бере всі властивості й записує пари "назва": значення в {}.
private fun StringBuilder.serializeObjectWithoutAnnotations(obj: Any) {
    val kClass = obj::class as KClass<Any>
    val properties = kClass.memberProperties

    properties.joinToStringBuilder(
        this, prefix = "{", postfix = "}"
    ){prop->
        this.serializeString(prop.name)
        append(": ")
        serializePropertyValue(prop.get(obj))
    }
}

// Записує одну пару "назва": значення. Назву бере з @JsonName (якщо є), значення перетворює
// через власний серіалізатор з @CustomSerializer (якщо є).
private fun StringBuilder.serializeProperty(prop: KProperty1<Any, *>, obj: Any) {
    val propName = prop.findAnnotation<JsonName>()?.name ?: prop.name
    serializeString(propName)
    append(": ")

    val value = prop.get(obj)
    val jsonValue = value?.let { prop.getSerializer()?.toJson(it) } ?: value
    serializePropertyValue(jsonValue)
}

// Повертає серіалізатор із @CustomSerializer або null. Бере object-екземпляр, а для звичайного класу створює новий
private fun KProperty<*>.getSerializer(): ValueSerializer<Any?>?{
    val serializerClass = this.findAnnotation<CustomSerializer>()?.serializerClass ?: return null
    val valueSerializer = serializerClass.objectInstance ?: serializerClass.createInstance()
    @Suppress("UNCHECKED_CAST")
    return valueSerializer as ValueSerializer<Any?>
}

// Записує значення залежно від типу. Для вкладених об'єктів викликає серіалізацію об'єкта знову (рекурсія).
private fun StringBuilder.serializePropertyValue(value: Any?){
    when (value) {
        null -> this.append("null")
        is Number -> append(value.toString())
        is Boolean -> append(value.toString())
        is String -> serializeString(value)
        is List<*> -> serializeList(value)
        else -> serializeObject(value)
    }
}

// Записує список у [] і для кожного елемента викликає serializePropertyValue.
private fun StringBuilder.serializeList(list: List<Any?>){
    list.joinToStringBuilder(this, prefix = "[", postfix = "]") {
        serializePropertyValue(it)
    }
}

// Записує рядок у лапках, екранувавши кожен спецсимвол.
private fun StringBuilder.serializeString(s: String){
    this.append('\"')
    s.forEach { append(it.escape()) }
    append('\"')
}

// Повертає екранований запис символу (\", \\, \n тощо) або сам символ, якщо екранування не потрібне.
private fun Char.escape(): Any{
    return when(this){
        '\"' -> "\\\""
        '\\' -> "\\\\"
        '\b' -> "\\b"
        '\u000C' -> "\\f"
        '\n' -> "\\n"
        '\r' -> "\\r"
        '\t' -> "\\t"
        else -> this
    }
}