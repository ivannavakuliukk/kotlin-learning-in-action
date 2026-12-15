package kotlin_in_action.section_13_dsl_constructions

import java.io.File

fun saveAndPrintLink(html: String, fileName: String ) {
    val file = File(fileName)
    file.writeText(html)
    println("Open in browser: ${file.absoluteFile.toURI()}")
}
