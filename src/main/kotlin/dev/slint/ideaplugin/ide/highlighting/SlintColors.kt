package dev.slint.ideaplugin.ide.highlighting

import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey

object SlintColors {
    val DOC_COMMENT = createTextAttributesKey("SLINT_DOC_COMMENT", DefaultLanguageHighlighterColors.DOC_COMMENT)
    val LINE_COMMENT = createTextAttributesKey("SLINT_LINE_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT)
    val STRING_LITERAL = createTextAttributesKey("SLINT_STRING_LITERAL", DefaultLanguageHighlighterColors.STRING)
    val KEYWORD = createTextAttributesKey("SLINT_KEYWORD", DefaultLanguageHighlighterColors.KEYWORD)
    val IDENTIFIER = createTextAttributesKey("SLINT_IDENTIFIER", DefaultLanguageHighlighterColors.IDENTIFIER)
    val NUMBER = createTextAttributesKey("SLINT_NUMBER", DefaultLanguageHighlighterColors.NUMBER)
    val BRACKETS = createTextAttributesKey("SLINT_BRACKETS", DefaultLanguageHighlighterColors.BRACKETS)
    val PARENTHESES = createTextAttributesKey("SLINT_PARENTHESES", DefaultLanguageHighlighterColors.PARENTHESES)
    val BRACES = createTextAttributesKey("SLINT_BRACES", DefaultLanguageHighlighterColors.BRACES)
    val DOT = createTextAttributesKey("SLINT_DOT", DefaultLanguageHighlighterColors.DOT)
    val COMMA = createTextAttributesKey("SLINT_COMMA", DefaultLanguageHighlighterColors.COMMA)
    val OPERATION_SIGN =
            createTextAttributesKey("SLINT_OPERATION_SIGN", DefaultLanguageHighlighterColors.OPERATION_SIGN)

    val COLOR_LITERAL = createTextAttributesKey("SLINT_COLOR_LITERAL", DefaultLanguageHighlighterColors.NUMBER)
    val LENGTH_LITERAL = createTextAttributesKey("SLINT_LENGTH_LITERAL", DefaultLanguageHighlighterColors.NUMBER)
    val DURATION_LITERAL = createTextAttributesKey("SLINT_DURATION_LITERAL", DefaultLanguageHighlighterColors.NUMBER)
    val ANGLE_LITERAL = createTextAttributesKey("SLINT_ANGLE_LITERAL", DefaultLanguageHighlighterColors.NUMBER)
    val RELATIVE_FONT_SIZE_LITERAL =
            createTextAttributesKey("SLINT_RELATIVE_FONT_SIZE_LITERAL", DefaultLanguageHighlighterColors.NUMBER)
    val BOOLEAN_LITERAL = createTextAttributesKey("SLINT_BOOLEAN_LITERAL", DefaultLanguageHighlighterColors.KEYWORD)
    val ALIGNMENT_LITERAL = createTextAttributesKey("SLINT_ALIGNMENT_LITERAL", DefaultLanguageHighlighterColors.KEYWORD)
    val BUILTIN_TYPE = createTextAttributesKey("SLINT_BUILTIN_TYPE", DefaultLanguageHighlighterColors.KEYWORD)

    val TYPE_NAME = createTextAttributesKey("SLINT_TYPE_NAME", DefaultLanguageHighlighterColors.CLASS_NAME)
    val TYPE_REFERENCE = createTextAttributesKey("SLINT_TYPE_REFERENCE", TYPE_NAME)
    val ATTRIBUTE = createTextAttributesKey("SLINT_ATTRIBUTE", DefaultLanguageHighlighterColors.METADATA)
    val BUILTIN_FUNCTION =
            createTextAttributesKey("SLINT_BUILTIN_FUNCTION", DefaultLanguageHighlighterColors.FUNCTION_CALL)
    val PARAMETER = createTextAttributesKey("SLINT_PARAMETER", DefaultLanguageHighlighterColors.PARAMETER)
    val FIELD_NAME = createTextAttributesKey("SLINT_FIELD_NAME", DefaultLanguageHighlighterColors.INSTANCE_FIELD)
    val FIELD_REFERENCE = createTextAttributesKey("SLINT_FIELD_REFERENCE", FIELD_NAME)
    val FUNCTION = createTextAttributesKey("SLINT_FUNCTION", DefaultLanguageHighlighterColors.FUNCTION_DECLARATION)
}
