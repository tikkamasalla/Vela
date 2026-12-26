package app.vela.core.inspect

/**
 * The longest name word that is no kind of food place, cut at an apostrophe: a list may hold "MCDONALD'S" or "MCDONALDS", and both contain "mcdonald". The word may stand in the
 * middle of a listed name, so nothing before the first letter that changes is lost.
 */
internal fun nameWord(name: String): String? {
    val w = partWords(name).filter { it.length >= 3 }
    return w.filter { it !in COMMON }.maxByOrNull { it.length } ?: w.maxByOrNull { it.length } ?: phraseStart(name) // "A&W" has no word of three letters
}

/** The words of a name for a search that looks for a part of the listed one: cut at the apostrophe, for "mcdonalds" is no part of "McDonald's" and "mcdonald" is part of every spelling. */
internal fun partWords(name: String): List<String> = InspectionMatcher.queryWords(name.replace(APOSTROPHE, " "))

/**
 * The first two words of a name as typed, for a search that looks for a phrase: "Chick-fil-A", "7-Eleven" and "A&W" keep their marks (their parts alone find nothing), "A & W" is
 * written together, a leading "The" goes, and the text ends at an apostrophe.
 */
internal fun phraseStart(name: String): String? {
    val words = name.replace(LONE_AMP, "$1&$2").trim().split(SPACE).filter { w -> w.any { it.isLetterOrDigit() } }
    val out = ArrayList<String>()
    for (w in if (words.size > 1 && words[0].equals("the", true)) words.drop(1) else words) {
        val cut = w.split(APOSTROPHE)[0]
        if (cut.isNotEmpty()) out.add(cut)
        if (cut.length < w.length || out.size == 2) break
    }
    return out.joinToString(" ").trim { !it.isLetterOrDigit() }.lowercase(java.util.Locale.ROOT).takeIf { it.length >= 2 }
}

private val LONE_AMP = Regex("""(?<!\p{L})(\p{L}) & (\p{L})(?!\p{L})""")
private val SPACE = Regex("""\s+""")
private val APOSTROPHE = Regex("['\u2019`\u02bc]")
private val COMMON = setOf(
    "pizza", "pizzeria", "grill", "kitchen", "coffee", "bakery", "express", "chinese", "mexican", "indian", "burger", "burgers", "sushi", "tavern", "house", "market", "lounge", "diner",
    "steakhouse", "company", "brewing", "breakfast", "sandwiches", "chicken", "tacos", "bistro", "wings", "buffet",
)
