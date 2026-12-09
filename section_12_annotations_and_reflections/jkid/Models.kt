package kotlin_in_action.section_12_annotations_and_reflections.jkid

import java.time.LocalDate

class Person(
    @JsonName("full_name")
    val name: String,
    val age: Int,
    @JsonExclude
    val email: String
)

interface Company{
    val name: String
}

class CompanyImpl(override val name: String) : Company

class Worker(
    val name: String,
    @DeserializeInterface(CompanyImpl::class) val company: Company
)

class Event(
    val title: String,
    @CustomSerializer(DateSerializer::class) val date: LocalDate
)