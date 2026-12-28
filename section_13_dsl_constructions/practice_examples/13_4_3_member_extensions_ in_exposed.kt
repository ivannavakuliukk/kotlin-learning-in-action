package kotlin_in_action.section_13_dsl_constructions.practice_examples


// 13.4.3 - Member extension functions: Internal DSL for SQL

/*
     Member extension — extension-функція або extension-властивість, оголошена всередині класу.
    - Вона має два receiver-и: extension receiver (тип, який розширюють) і dispatch receiver (об'єкт класу,
      у якому її оголошено). Усередині доступні члени обох.
    - Викликати її можна лише в контексті цього класу, тому в DSL так обмежують, де розширення доречне,
      і не засмічують решту коду.
    - Приклад із практики — Exposed, внутрішній DSL для SQL: таблиця це клас, а функції стовпців
      і модифікатори (autoIncrement, primaryKey) оголошені всередині нього як member extensions.
    - Структура коду повторює структуру таблиці, а за описом можна згенерувати SQL.
*/

// Завдання 1: Описати таблицю через власний спрощений DSL у стилі Exposed: функції створення стовпців
// і модифікатори як member extensions усередині класу таблиці, які неможливо викликати поза нею.
class DbColumn(
    val name: String,
    val type: String,
    val modifiers: MutableList<String> = mutableListOf()
) {
    fun modifier(name: String){
        modifiers.add(name)
    }
}

abstract class DbTable(
    val name: String,
    val columns: MutableList<DbColumn> = mutableListOf()
){
    fun integer(name: String): DbColumn {
        val newColumn = DbColumn(name, "INT")
        columns.add(newColumn)
        return newColumn
    }

    fun varchar(name: String, length: Int): DbColumn {
        val newColumn = DbColumn(name, "VARCHAR($length)")
        columns.add(newColumn)
        return newColumn
    }

    // обидві функції мають два receiver - extension DbColumn та dispatcher DbTable
    // метод можна викликати лише в скоупі(контексті) DbTable
    fun DbColumn.autoIncrement(): DbColumn {
        this.modifier("AUTO_INCREMENT")
        return this
    }

    fun DbColumn.primaryKey(): DbColumn {
        this.modifier("PRIMARY KEY")
        return this
    }

    // Завдання 2: Згенерувати з опису таблиці SQL-запит CREATE TABLE.
    override fun toString(): String {
        return buildString {
            append("CREATE TABLE ")
            append(this@DbTable.name)
            append(" (")

            this@DbTable.columns.forEachIndexed { index, column ->
                if(index != 0) append(", ")
                append(column.name)
                append(" ")
                append(column.type)
                append(" ")

                column.modifiers.forEachIndexed { index, modifier ->
                    append(modifier)
                    if(index != column.modifiers.size - 1 ) append(" ")
                }
            }

            append(")")
        }
    }

}

object Book: DbTable("Book"){
    val id = integer("id").autoIncrement().primaryKey()
    val title = varchar("name", 50)
}


fun main() {
    println("Task 1")
    // Compilation error - unresolved reference autoincrement
//    val column = DbColumn("NAME", "INT").autoIncrement()

    println("\nTask 2")
    println(Book)
}