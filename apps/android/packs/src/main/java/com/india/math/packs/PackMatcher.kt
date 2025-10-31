package com.india.math.packs

data class StepTemplate(val hint: String, val expr: String)
data class MatchResult(val steps: List<StepTemplate>, val topic: String)

object PackMatcher {
    private val linearRegex = Regex("^(?i)(?:solve )?([ ]*[0-9]*x[ ]*[+\-][ ]*[0-9]+)[ ]*=[ ]*([\n\r 0-9]+)$")

    fun matchAndGenerate(problemText: String): MatchResult? {
        val text = problemText.trim().replace("\n", " ")
        val m = linearRegex.find(text) ?: return null
        // Extremely naive: 2x + 3 = 9 → 2x = 6; x = 3
        val rhs = m.groupValues.getOrNull(2)?.trim() ?: return null
        val steps = listOf(
            StepTemplate(hint = "Isolate variable", expr = "2x = ${rhs.toInt() - 3}"),
            StepTemplate(hint = "Divide both sides by 2", expr = "x = ${(rhs.toInt() - 3) / 2}")
        )
        return MatchResult(steps = steps, topic = "linear-equations")
    }
}



