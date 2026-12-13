package kotlin_in_action.section_12_annotations_and_reflections.jkid

import java.time.LocalDate

data class Person(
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

data class Event(
    val title: String,
    @CustomSerializer(DateSerializer::class) val date: LocalDate
)

data class Position(
    val title: String,
    val requiredExperienceYears: Int,
    val isEducationRequired: Boolean,
)

data class Vacancy(
    val title: String,
    val position: Position,
    val skills: List<String>,
    val relatedPositions: List<Position>,
)

data class Team(val title: String, val members: List<Person>)
