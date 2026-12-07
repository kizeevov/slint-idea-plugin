package dev.slint.ideaplugin.ide.highlighting

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.tree.IElementType
import dev.slint.ideaplugin.lang.lexer.SlintLexer
import dev.slint.ideaplugin.lang.psi.SlintElementTypes
import dev.slint.ideaplugin.lang.psi.SLINT_BRACES
import dev.slint.ideaplugin.lang.psi.SLINT_BRACKETS
import dev.slint.ideaplugin.lang.psi.SLINT_KEYWORDS
import dev.slint.ideaplugin.lang.psi.SLINT_KEYWORDS_CONTROL
import dev.slint.ideaplugin.lang.psi.SLINT_KEYWORDS_OTHER
import dev.slint.ideaplugin.lang.psi.SLINT_NUMERIC_LITERAL
import dev.slint.ideaplugin.lang.psi.SLINT_OPERATORS
import dev.slint.ideaplugin.lang.psi.SLINT_PARENTHESES

class SlintSyntaxHighlighter : SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = SlintLexer()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> =
        pack(attributes[tokenType])

    companion object {
        private val attributes = buildMap<IElementType, TextAttributesKey> {
            put(SlintElementTypes.DOC_COMMENT, SlintColors.DOC_COMMENT)
            put(SlintElementTypes.LINE_COMMENT, SlintColors.LINE_COMMENT)
            put(SlintElementTypes.STRING_LITERAL, SlintColors.STRING_LITERAL)
            put(SlintElementTypes.COLOR_LITERAL, SlintColors.COLOR_LITERAL)
            put(SlintElementTypes.IDENTIFIER, SlintColors.IDENTIFIER)
            put(SlintElementTypes.AT, SlintColors.ATTRIBUTE)

            fillMap(this, SLINT_KEYWORDS, SlintColors.KEYWORD)
            fillMap(this, SLINT_KEYWORDS_OTHER, SlintColors.KEYWORD)
            fillMap(this, SLINT_KEYWORDS_CONTROL, SlintColors.KEYWORD)

            fillMap(this, SLINT_OPERATORS, SlintColors.OPERATION_SIGN)
            put(SlintElementTypes.COMMA, SlintColors.COMMA)

            fillMap(this, SLINT_BRACKETS, SlintColors.BRACKETS)
            fillMap(this, SLINT_BRACES, SlintColors.BRACES)
            fillMap(this, SLINT_PARENTHESES, SlintColors.PARENTHESES)

            fillMap(this, SLINT_NUMERIC_LITERAL, SlintColors.NUMBER)
        }
    }
}
