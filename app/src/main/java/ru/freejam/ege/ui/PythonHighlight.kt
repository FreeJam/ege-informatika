package ru.freejam.ege.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

/**
 * Minimal Python syntax highlighter. No external dependency: a small tokenizer is enough
 * for the short snippets used in the cheat sheets.
 */

private val KEYWORDS = setOf(
    "and", "as", "assert", "async", "await", "break", "class", "continue", "def", "del",
    "elif", "else", "except", "False", "finally", "for", "from", "global", "if", "import",
    "in", "is", "lambda", "None", "nonlocal", "not", "or", "pass", "raise", "return",
    "True", "try", "while", "with", "yield",
)

private val BUILTINS = setOf(
    "abs", "all", "any", "bin", "bool", "chr", "dict", "enumerate", "filter", "float",
    "format", "frozenset", "hex", "int", "isinstance", "iter", "len", "list", "map", "max",
    "min", "next", "oct", "open", "ord", "pow", "print", "range", "repr", "reversed",
    "round", "set", "sorted", "str", "sum", "tuple", "type", "zip",
)

private sealed interface Tok {
    data class Word(val text: String) : Tok
    data class Str(val text: String) : Tok
    data class Num(val text: String) : Tok
    data class Comment(val text: String) : Tok
    data class Plain(val text: String) : Tok
}

private fun isIdentStart(c: Char) = c == '_' || c.isLetter()
private fun isIdentPart(c: Char) = c == '_' || c.isLetterOrDigit()

/** Splits one line of Python into tokens. Triple-quoted strings are handled line by line. */
private fun tokenize(line: String): List<Tok> {
    val out = mutableListOf<Tok>()
    var i = 0
    val n = line.length
    while (i < n) {
        val c = line[i]
        when {
            c == '#' -> {
                out += Tok.Comment(line.substring(i))
                return out
            }
            c == '"' || c == '\'' -> {
                val quote = c
                var j = i + 1
                while (j < n && line[j] != quote) {
                    if (line[j] == '\\') j++
                    j++
                }
                val end = minOf(j + 1, n)
                out += Tok.Str(line.substring(i, end))
                i = end
            }
            c.isDigit() -> {
                var j = i
                while (j < n && (line[j].isLetterOrDigit() || line[j] == '.' || line[j] == '_')) j++
                out += Tok.Num(line.substring(i, j))
                i = j
            }
            isIdentStart(c) -> {
                var j = i
                while (j < n && isIdentPart(line[j])) j++
                out += Tok.Word(line.substring(i, j))
                i = j
            }
            else -> {
                var j = i
                while (j < n && !isIdentStart(line[j]) && !line[j].isDigit() &&
                    line[j] != '"' && line[j] != '\'' && line[j] != '#'
                ) j++
                if (j == i) j++
                out += Tok.Plain(line.substring(i, j))
                i = j
            }
        }
    }
    return out
}

private class Palette(
    val keyword: Color,
    val builtin: Color,
    val string: Color,
    val number: Color,
    val comment: Color,
    val plain: Color,
    val call: Color,
)

@Composable
private fun palette(): Palette {
    val cs = MaterialTheme.colorScheme
    return remember(cs) {
        Palette(
            keyword = cs.tertiary,
            builtin = cs.secondary,
            string = Color(0xFF7DD3A8),
            number = Color(0xFFF2B86B),
            comment = cs.onSurfaceVariant.copy(alpha = 0.75f),
            plain = cs.onSurface,
            call = cs.primary,
        )
    }
}

/** Returns the code as an [AnnotatedString] with syntax colours applied. */
@Composable
fun highlightPython(code: String): AnnotatedString {
    val p = palette()
    return remember(code, p) {
        buildAnnotatedString {
            code.split('\n').forEachIndexed { idx, line ->
                if (idx > 0) append('\n')
                val toks = tokenize(line)
                toks.forEachIndexed { tIdx, tok ->
                    when (tok) {
                        is Tok.Word -> {
                            val next = toks.getOrNull(tIdx + 1)
                            val isCall = next is Tok.Plain && next.text.startsWith("(")
                            val style = when {
                                tok.text in KEYWORDS -> SpanStyle(color = p.keyword, fontWeight = FontWeight.Bold)
                                tok.text in BUILTINS -> SpanStyle(color = p.builtin)
                                isCall -> SpanStyle(color = p.call)
                                else -> SpanStyle(color = p.plain)
                            }
                            withStyle(style) { append(tok.text) }
                        }
                        is Tok.Str -> withStyle(SpanStyle(color = p.string)) { append(tok.text) }
                        is Tok.Num -> withStyle(SpanStyle(color = p.number)) { append(tok.text) }
                        is Tok.Comment -> withStyle(
                            SpanStyle(color = p.comment, fontStyle = FontStyle.Italic)
                        ) { append(tok.text) }
                        is Tok.Plain -> withStyle(SpanStyle(color = p.plain)) { append(tok.text) }
                    }
                }
            }
        }
    }
}
