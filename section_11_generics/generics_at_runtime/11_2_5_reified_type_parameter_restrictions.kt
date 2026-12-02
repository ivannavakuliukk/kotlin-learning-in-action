package kotlin_in_action.section_11_generics.generics_at_runtime

// 11.2.5 - Reified type parameters come with restrictions

class Report(val title: String) {
    companion object {
        fun createDefault(): Report = Report("Default report")
    }
}

// 1. Не можна створювати екземпляр класу, заданого параметром типу.

// inline fun <reified T> createInstance(): T {
//     return T()
// }


// 2. Не можна викликати методи companion object
// класу, заданого параметром типу.

// inline fun <reified T> createDefaultInstance(): T {
//     return T.createDefault()
// }


// 3. Не можна використовувати non-reified параметр типу
// як аргумент типу для reified-параметра.

inline fun <reified T> getTypeName(): String? =
    T::class.simpleName

// fun <T> printTypeName() {
//     println(getTypeName<T>())
// }


// 4. Не можна позначати параметри типу класів як reified.

// class Container<reified T>(val value: T)


// 5. Не можна позначати параметри типу
// неінлайнових функцій як reified.

// fun <reified T> getClassName(): String {
//     return T::class.java.simpleName
// }