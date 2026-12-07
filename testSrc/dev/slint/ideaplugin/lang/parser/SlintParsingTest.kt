package dev.slint.ideaplugin.lang.parser

import com.intellij.testFramework.ParsingTestCase

class SlintParsingTest : ParsingTestCase("parser", "slint", SlintParserDefinition()) {

    override fun getTestDataPath(): String = "src/testData"

    override fun skipSpaces(): Boolean = false

    override fun includeRanges(): Boolean = true

    fun testKeysSimple() = doTest(true)
    fun testKeysModifiers() = doTest(true)
    fun testMarkdownBasic() = doTest(true)
    fun testMarkdownConcatenated() = doTest(true)
    fun testStyledText() = doTest(true)
    fun testPostfixChainPropertyInit() = doTest(true)
    fun testPostfixChains() = doTest(true)
    fun testPostfixInvalid() = doTest(true)
    fun testIdentifiersWithLowline() = doTest(true)
    fun testIfBrackets() = doTest(true)
    fun testIfElseChain() = doTest(true)
    fun testReturnWithoutValue() = doTest(true)
    fun testCallbackExpressionBody() = doTest(true)
    fun testChangedCallbackExpressionBody() = doTest(true)
    fun testEnumTrailingComma() = doTest(true)
    fun testInOutUnderscore() = doTest(true)
    fun testParsingTest() = doTest(true)

    fun testMemberAttributes() {
        parseFile(
            "MemberAttributes",
            """
            |component Foo {
            |    @shadowable @deprecated("Use bar")
            |    in-out property <int> old;
            |
            |    @deprecated("Use new callback")
            |    callback changed-old();
            |
            |    @testable
            |    public function test() {}
            |}
            """.trimMargin()
        )
        ensureNoErrorElements()
    }

    fun testStructFieldDefaults() {
        parseFile(
            "StructFieldDefaults",
            """
            |struct Player {
            |    name: string = "unknown",
            |    score: int = 42,
            |}
            |
            |component Foo {
            |    in property <Player> player;
            |}
            """.trimMargin()
        )
        ensureNoErrorElements()
    }

    fun testRustAttr() {
        parseFile(
            "RustAttr",
            """
            |@rust-attr(derive(Clone, Debug))
            |struct Foo {
            |    value: int,
            |}
            |
            |@rustattr(cfg(test))
            |enum Bar {
            |    A,
            |    B,
            |}
            |
            |@rust-attr(serde(rename_all = "camelCase"))
            |export struct Baz {
            |    value: string,
            |}
            """.trimMargin()
        )
        ensureNoErrorElements()
    }
}
