package kotlin_in_action.section_12_annotations_and_reflections.jkid

fun <T> Iterable<T>.joinToStringBuilder(
    stringBuilder: StringBuilder,
    separator: CharSequence = ", ",
    prefix: CharSequence = "",
    postfix: CharSequence = "",
    limit: Int = -1,
    truncated: CharSequence = "...",
    callback: ((T) -> Unit)? = null
): StringBuilder {
    return joinTo(stringBuilder, separator, prefix, postfix, limit, truncated) {
        if (callback == null) return@joinTo it.toString()
        callback(it)
        ""
    }
}