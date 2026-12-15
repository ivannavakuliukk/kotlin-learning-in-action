package kotlin_in_action.section_13_dsl_constructions.lambda_with_receivers

import kotlin_in_action.section_13_dsl_constructions.saveAndPrintLink
import kotlinx.html.BODY
import kotlinx.html.UL
import kotlinx.html.a
import kotlinx.html.body
import kotlinx.html.h2
import kotlinx.html.head
import kotlinx.html.html
import kotlinx.html.li
import kotlinx.html.meta
import kotlinx.html.stream.createHTML
import kotlinx.html.title
import kotlinx.html.ul

// 13.2.3 - Kotlin builders: Enabling abstraction and reuse

/*
    Type-safe builders можна розширювати й повторно використовувати, як і звичайний код.
    - Повторювані шматки DSL виносяться у власні функції. Щоб функція викликалась лише там, де це
      доречно, її оголошують як extension для receiver type відповідного блоку (наприклад, для елемента списку).
    - Так можна створювати власні блоки вищого рівня, які об'єднують кілька елементів,
      і складати з них структуру з готових частин.
    - Власний блок може приймати лямбду з receiver, у якій викликач задає вміст.
      Для цього створюють окремий клас-білдер, який збирає дані, а потім перетворює їх на структуру.
    - У результаті код читається як опис структури, а зміни вносяться в одному місці.
*/

// Завдання 1: Побудувати сторінку з двома меню без виділення повторюваного коду
// і побачити, які шматки повторюються.
class MenuItem(
    val name: String,
    val link: String
)

private val mainMenuItems = listOf(
    MenuItem("Kotlin", "https://kotlinlang.org"),
    MenuItem("Documentation", "https://kotlinlang.org/docs/home.html"),
    MenuItem("Блог", "https://blog.jetbrains.com/kotlin/"),
    MenuItem("Playground", "https://play.kotlinlang.org"),
)

private val helpMenuItems = listOf(
    MenuItem("Питання", "https://stackoverflow.com/questions/tagged/kotlin"),
    MenuItem("Вихідний код", "https://github.com/JetBrains/kotlin"),
)

fun createMenuPageManually(): String {
    return createHTML().html {
        head {
            meta(charset = "UTF-8")
            title { +"Menu" }
        }
        body {
            h2 { +"Меню: Головне" }
            ul {
                mainMenuItems.forEach {
                    li {
                        + "${it.name}: "
                        a(href = it.link) { +it.link } // код повторюється для кожного пункту
                    }
                }
            }
            // блок, який повторюється двічі
            h2 { +"Меню: Допомога" }
            ul {
                helpMenuItems.forEach {
                    li {
                        + "${it.name}: "
                        a(href = it.link) { +it.link }
                    }
                }
            }
        }
    }
}

// Завдання 2: Винести повторюваний шматок у функцію-розширення, яка працює лише всередині списку.
fun UL.listItem(menuItem: MenuItem){
    this.li {
            + "${menuItem.name}: "
            a(href = menuItem.link) { +menuItem.link }
    }
}

fun createMenuPageV2(): String {
    return createHTML().html {
        head {
            meta(charset = "UTF-8")
            title { +"Menu" }
        }
        body {
            h2 { +"Меню: Головне" }
            ul {
                mainMenuItems.forEach {
                    listItem(it)
                }
            }
            // блок, який повторюється двічі
            h2 { +"Меню: Допомога" }
            ul {
                helpMenuItems.forEach {
                    listItem(it)
                }
            }
        }
    }
}

// Завдання 3: Створити власний блок меню з лямбдою з receiver і власним класом-білдером,
// який збирає назву та пункти, і скласти з нього сторінку з двома меню.
@HtmlTagMarker
class Menu{
    var title: String = ""
    val items = mutableListOf<MenuItem>()

    fun item(name: String, link: String) {
        items.add(MenuItem(name, link))
    }

    fun item(item: MenuItem){
        items.add(item)
    }
}

fun BODY.menu(init: Menu.() -> Unit) {
    val menu = Menu()
    menu.init()

    h2 { +menu.title }
    ul{
        menu.items.forEach {
            listItem(it)
        }
    }
}

fun createMenuPageV3(): String {
    return createHTML().html {
        head {
            meta(charset = "UTF-8")
            title { +"Menu" }
        }
        body {
            menu {
                title = "Меню: Головна"
                mainMenuItems.forEach {
                    item(it)
                }
            }
            menu {
                title = "Меню: Допомога"
                helpMenuItems.forEach {
                    item(it)
                }
            }
        }
    }
}

fun main() {
    println("Task 1")
    println(
        createMenuPageManually()
    )
//    saveAndPrintLink(createMenuPageManually(), "src/kotlin_in_action/section_13_dsl_constructions/lambda_with_receivers/menu_page.html")

    println("\nTask 2")
    println(createMenuPageV2())
//    saveAndPrintLink(createMenuPageV2(), "src/kotlin_in_action/section_13_dsl_constructions/lambda_with_receivers/menu_page.html")

    println("\nTask 3")
    println(createMenuPageV3())
    saveAndPrintLink(createMenuPageV3(), "src/kotlin_in_action/section_13_dsl_constructions/lambda_with_receivers/menu_page.html")
}