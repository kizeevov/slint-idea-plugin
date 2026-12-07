package dev.slint.ideaplugin.ide.annotator

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.psi.PsiElement
import com.intellij.psi.TokenType
import com.intellij.psi.util.elementType
import dev.slint.ideaplugin.ide.highlighting.SlintColors
import dev.slint.ideaplugin.lang.psi.SlintElementTypes

class SlintAnnotator : Annotator {
    private companion object {
        private val BASIC_COLORS = setOf(
            "black", "silver", "gray", "white", "maroon", "red", "purple", "fuchsia",
            "green", "lime", "olive", "yellow", "navy", "blue", "teal", "aqua"
        )
        private val ATTRIBUTE_NAMES = setOf("deprecated", "shadowable", "testable", "rust-attr", "rustattr")
        private val BUILTIN_FUNCTION_NAMES = setOf(
            "children", "image-url", "image_url", "tr", "keys", "markdown",
            "linear-gradient", "linear_gradient", "radial-gradient", "radial_gradient",
            "conic-gradient", "conic_gradient"
        )
    }

    override fun annotate(element: PsiElement, holder: AnnotationHolder) {
        when (element.elementType) {
            SlintElementTypes.CHANGED_KEYWORD ->
                annotateWithInfo(element, holder, SlintColors.KEYWORD)

            SlintElementTypes.LENGTH_LITERAL,
            SlintElementTypes.PHYSICAL_LENGTH_LITERAL ->
                annotateWithInfo(element, holder, SlintColors.LENGTH_LITERAL)

            SlintElementTypes.DURATION_LITERAL ->
                annotateWithInfo(element, holder, SlintColors.DURATION_LITERAL)

            SlintElementTypes.ANGLE_LITERAL ->
                annotateWithInfo(element, holder, SlintColors.ANGLE_LITERAL)

            SlintElementTypes.RELATIVE_FONT_SIZE_LITERAL ->
                annotateWithInfo(element, holder, SlintColors.RELATIVE_FONT_SIZE_LITERAL)

            SlintElementTypes.AT -> annotateAt(element, holder)
            SlintElementTypes.IDENTIFIER -> annotateIdentifier(element, holder)
        }
    }

    private fun annotateAt(element: PsiElement, holder: AnnotationHolder) {
        val nameElement = element.nextVisibleSibling() ?: return
        if (nameElement.elementType != SlintElementTypes.IDENTIFIER) return

        val attributesKey = when (nameElement.text) {
            in ATTRIBUTE_NAMES -> SlintColors.ATTRIBUTE
            in BUILTIN_FUNCTION_NAMES -> SlintColors.BUILTIN_FUNCTION
            else -> return
        }

        annotateWithInfo(element, holder, attributesKey)
    }

    private fun annotateIdentifier(element: PsiElement, holder: AnnotationHolder) {
        val parentType = element.parent?.elementType
        val previous = element.previousVisibleSibling()
        val next = element.nextVisibleSibling()

        val attributesKey = when {
            previous?.elementType == SlintElementTypes.AT -> when (element.text) {
                in ATTRIBUTE_NAMES -> SlintColors.ATTRIBUTE
                in BUILTIN_FUNCTION_NAMES -> SlintColors.BUILTIN_FUNCTION
                else -> null
            }
            parentType == SlintElementTypes.COMPONENT_NAME -> SlintColors.TYPE_NAME
            parentType == SlintElementTypes.BUILTIN_TYPE -> SlintColors.BUILTIN_TYPE
            parentType == SlintElementTypes.BOOLEAN_LITERAL -> SlintColors.BOOLEAN_LITERAL
            parentType == SlintElementTypes.ALIGNMENT_LITERAL -> SlintColors.ALIGNMENT_LITERAL
            parentType == SlintElementTypes.FIELD_IDENTIFIER -> SlintColors.FIELD_NAME
            parentType == SlintElementTypes.TYPE -> SlintColors.TYPE_REFERENCE
            parentType == SlintElementTypes.PROPERTY_EXPRESSION ||
                    parentType == SlintElementTypes.PROPERTY_EXPRESSION_COMPOSITE -> SlintColors.FIELD_REFERENCE
            parentType == SlintElementTypes.ENUM_DEFINITION -> SlintColors.FIELD_NAME
            parentType == SlintElementTypes.LITERAL_EXPRESSION &&
                    element.text.lowercase() in BASIC_COLORS -> SlintColors.COLOR_LITERAL

            previous?.elementType == SlintElementTypes.FUNCTION ||
                    previous?.elementType == SlintElementTypes.CALLBACK -> SlintColors.FUNCTION
            previous?.elementType == SlintElementTypes.CHANGED_KEYWORD -> SlintColors.FIELD_REFERENCE

            parentType == SlintElementTypes.MEMBER_ACCESS -> {
                if (element.parent?.nextVisibleSibling()?.elementType == SlintElementTypes.FUNCTION_CALL) {
                    SlintColors.FUNCTION
                } else {
                    SlintColors.FIELD_REFERENCE
                }
            }

            next?.elementType == SlintElementTypes.FUNCTION_CALL -> SlintColors.FUNCTION
            element.isFollowedByFatArrow() -> SlintColors.FUNCTION
            element.isCallbackHandlerName() -> SlintColors.FUNCTION
            element.isFollowedBySpaceship() -> SlintColors.FIELD_NAME
            parentType == SlintElementTypes.POSTFIX_EXPRESSION -> SlintColors.FIELD_REFERENCE

            next?.text == ":" &&
                    (previous?.elementType == SlintElementTypes.LPAREN ||
                            previous?.elementType == SlintElementTypes.COMMA) -> SlintColors.PARAMETER

            (next?.text == ":" || next?.elementType == SlintElementTypes.SEMICOLON) &&
                    (previous?.elementType == SlintElementTypes.PROPERTY ||
                            previous?.elementType == SlintElementTypes.GREATER_THAN) -> SlintColors.FIELD_NAME

            else -> null
        }

        if (attributesKey != null) {
            annotateWithInfo(element, holder, attributesKey)
        }
    }

    private fun PsiElement.previousVisibleSibling(): PsiElement? {
        var sibling = prevSibling
        while (sibling != null && sibling.isInvisible()) {
            sibling = sibling.prevSibling
        }
        return sibling
    }

    private fun PsiElement.nextVisibleSibling(): PsiElement? {
        var sibling = nextSibling
        while (sibling != null && sibling.isInvisible()) {
            sibling = sibling.nextSibling
        }
        return sibling
    }

    private fun PsiElement.isInvisible(): Boolean =
        elementType == TokenType.WHITE_SPACE ||
                elementType == SlintElementTypes.LINE_COMMENT ||
                elementType == SlintElementTypes.DOC_COMMENT

    private fun PsiElement.isFollowedByFatArrow(): Boolean {
        val next = nextVisibleSibling() ?: return false
        return next.text == "=>" ||
                (next.text == "=" && next.nextVisibleSibling()?.text == ">")
    }

    private fun PsiElement.isCallbackHandlerName(): Boolean {
        val openParenthesis = nextVisibleSibling() ?: return false
        if (openParenthesis.elementType != SlintElementTypes.LPAREN) return false

        var depth = 0
        var sibling: PsiElement? = openParenthesis
        while (sibling != null) {
            when (sibling.elementType) {
                SlintElementTypes.LPAREN -> depth++
                SlintElementTypes.RPAREN -> {
                    depth--
                    if (depth == 0) {
                        val afterParameters = sibling.nextVisibleSibling() ?: return false
                        return afterParameters.text == "=>" ||
                                (afterParameters.text == "=" &&
                                        afterParameters.nextVisibleSibling()?.text == ">")
                    }
                }
            }
            sibling = sibling.nextSibling
        }
        return false
    }

    private fun PsiElement.isFollowedBySpaceship(): Boolean {
        val next = nextVisibleSibling() ?: return false
        if (next.text == "<=>") return true
        if (next.text == "<=" && next.nextVisibleSibling()?.text == ">") return true
        return next.text == "<" &&
                next.nextVisibleSibling()?.text == "=" &&
                next.nextVisibleSibling()?.nextVisibleSibling()?.text == ">"
    }

    private fun annotateWithInfo(
        element: PsiElement,
        holder: AnnotationHolder,
        attributesKey: TextAttributesKey
    ) {
        holder.newSilentAnnotation(HighlightSeverity.INFORMATION)
            .range(element.textRange)
            .textAttributes(attributesKey)
            .create()
    }
}
