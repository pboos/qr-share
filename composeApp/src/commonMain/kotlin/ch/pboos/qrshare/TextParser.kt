package ch.pboos.qrshare

data class ParsedText(
    val url: String?,
    val remainingText: String
)

object TextParser {
    private val urlPattern = Regex(
        pattern = """https?://[^\s]+""",
        option = RegexOption.IGNORE_CASE
    )
    
    fun parse(text: String): ParsedText {
        val url = urlPattern.find(text)?.value
        val remainingText = if (url != null) {
            text.replace(url, "").trim()
        } else {
            text.trim()
        }
        
        return ParsedText(
            url = url,
            remainingText = remainingText
        )
    }
}
