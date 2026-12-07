package dev.slint.ideaplugin.lang.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.PsiBuilderUtil
import com.intellij.lang.parser.GeneratedParserUtilBase
import com.intellij.psi.TokenType
import dev.slint.ideaplugin.SLINT_BUNDLE
import dev.slint.ideaplugin.SlintBundle
import org.jetbrains.annotations.PropertyKey

class SlintParserUtil  : GeneratedParserUtilBase() {
    companion object {
        @JvmStatic
        fun consumeWithError(
                b: PsiBuilder,
                level: Int,
                rule: Parser,
                @PropertyKey(resourceBundle = SLINT_BUNDLE) messageKey: String
        ): Boolean {
            val marker = b.mark()
            val result = rule.parse(b, level)
            if (result) {
                marker.error(SlintBundle.message(messageKey))
            }
            else {
                marker.rollbackTo()
            }
            return result
        }

        @JvmStatic
        fun isNewLine(b: PsiBuilder, @Suppress("UNUSED_PARAMETER") level: Int): Boolean {
            val step = -1
            val prevTokenType = b.rawLookup(step) ?: return true
            return prevTokenType == TokenType.WHITE_SPACE &&
                    PsiBuilderUtil.rawTokenText(b, step).contains('\n')
        }

        @JvmStatic
        fun isWhiteSpace(b: PsiBuilder, @Suppress("UNUSED_PARAMETER") level: Int): Boolean {
            return b.rawLookup(-1) == TokenType.WHITE_SPACE
        }

        /**
         * Consumes a balanced `(...)` group used by `@rust-attr(...)`.
         * The content is arbitrary Rust attribute syntax, so it is skipped token by token.
         */
        @JvmStatic
        fun parseRustAttrArguments(builder: PsiBuilder, @Suppress("UNUSED_PARAMETER") level: Int): Boolean {
            if (builder.tokenText != "(") return false

            var depth = 0
            while (!builder.eof()) {
                when (builder.tokenText) {
                    "(" -> depth++
                    ")" -> {
                        depth--
                        if (depth == 0) {
                            builder.advanceLexer()
                            return true
                        }
                    }
                }
                builder.advanceLexer()
            }
            return false
        }
    }
}