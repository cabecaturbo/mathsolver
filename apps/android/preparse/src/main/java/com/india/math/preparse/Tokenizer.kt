package com.india.math.preparse

enum class TokenType { NUMBER, VARIABLE, OPERATOR, LPAREN, RPAREN, EQUALS, FRACTION, ROOT, UNKNOWN }

data class Token(val type: TokenType, val value: String)

object Tokenizer {
    private val operatorChars = setOf('+', '-', '*', '×', '÷', '/', '^')

    fun normalize(input: String): String = input.trim().replace("\n", " ").replace("×", "*").replace("÷", "/")

    fun detectLatex(input: String): Boolean =
        listOf("\\frac", "\\sqrt", "^", "_", "{", "}").any { input.contains(it) }

    fun tokenize(input: String): List<Token> {
        val s = normalize(input)
        val tokens = mutableListOf<Token>()
        var i = 0
        while (i < s.length) {
            val c = s[i]
            when {
                c.isWhitespace() -> i++
                c.isDigit() -> {
                    val start = i
                    i++
                    while (i < s.length && (s[i].isDigit() || s[i] == '.')) i++
                    tokens += Token(TokenType.NUMBER, s.substring(start, i))
                }
                c.isLetter() -> {
                    val start = i
                    i++
                    while (i < s.length && s[i].isLetterOrDigit()) i++
                    tokens += Token(TokenType.VARIABLE, s.substring(start, i))
                }
                c == '(' -> { tokens += Token(TokenType.LPAREN, "("); i++ }
                c == ')' -> { tokens += Token(TokenType.RPAREN, ")"); i++ }
                c == '=' -> { tokens += Token(TokenType.EQUALS, "="); i++ }
                c == '√' -> { tokens += Token(TokenType.ROOT, "√"); i++ }
                operatorChars.contains(c) -> { tokens += Token(TokenType.OPERATOR, c.toString()); i++ }
                else -> { tokens += Token(TokenType.UNKNOWN, c.toString()); i++ }
            }
        }
        return tokens
    }
}



