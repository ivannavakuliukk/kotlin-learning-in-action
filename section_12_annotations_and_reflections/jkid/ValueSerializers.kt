package kotlin_in_action.section_12_annotations_and_reflections.jkid

import java.time.LocalDate

object DateSerializer: ValueSerializer<LocalDate> {
    override fun toJson(value: LocalDate): Any? = value.toString()
    override fun fromJson(jsonValue: Any?): LocalDate = LocalDate.parse(jsonValue as String)
}