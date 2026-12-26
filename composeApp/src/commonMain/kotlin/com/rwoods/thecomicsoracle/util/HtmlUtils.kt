package com.rwoods.thecomicsoracle.util

private val HTML_TAG_REGEX = Regex("<[^>]*>")
private val MULTI_NEWLINE_REGEX = Regex("\\n{3,}")

fun String.stripHtml(): String {
    return this
        .replace(Regex("<br\\s*/?>", RegexOption.IGNORE_CASE), "\n")
        .replace(Regex("</p>", RegexOption.IGNORE_CASE), "\n\n")
        .replace(HTML_TAG_REGEX, "")
        .replace("&amp;", "&")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .replace("&quot;", "\"")
        .replace("&#39;", "'")
        .replace("&nbsp;", " ")
        .replace(MULTI_NEWLINE_REGEX, "\n\n")
        .trim()
}
