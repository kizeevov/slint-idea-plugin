package dev.slint.ideaplugin.ide.highlighting

import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.openapi.options.colors.AttributesDescriptor
import com.intellij.openapi.options.colors.ColorDescriptor
import com.intellij.openapi.options.colors.ColorSettingsPage
import dev.slint.ideaplugin.SlintBundle
import dev.slint.ideaplugin.SlintIcons
import dev.slint.ideaplugin.lang.SlintLanguage
import javax.swing.Icon

class SlintColorSettingsPage : ColorSettingsPage {

    override fun getDisplayName(): String = SlintLanguage.displayName

    override fun getIcon(): Icon = SlintIcons.SLINT

    override fun getHighlighter(): SyntaxHighlighter = SlintSyntaxHighlighter()

    override fun getAttributeDescriptors(): Array<AttributesDescriptor> = ATTRIBUTE_DESCRIPTORS

    override fun getColorDescriptors(): Array<ColorDescriptor> = ColorDescriptor.EMPTY_ARRAY

    override fun getAdditionalHighlightingTagToDescriptorMap(): Map<String, TextAttributesKey> = TAG_TO_DESCRIPTOR

    override fun getDemoText(): String = DEMO_TEXT

    private companion object {
        private fun descriptor(key: String, attributesKey: TextAttributesKey) =
            AttributesDescriptor(SlintBundle.message(key), attributesKey)

        private val ATTRIBUTE_DESCRIPTORS = arrayOf(
            descriptor("color.settings.attribute.comment.line", SlintColors.LINE_COMMENT),
            descriptor("color.settings.attribute.comment.doc", SlintColors.DOC_COMMENT),
            descriptor("color.settings.attribute.string", SlintColors.STRING_LITERAL),
            descriptor("color.settings.attribute.keyword", SlintColors.KEYWORD),
            descriptor("color.settings.attribute.identifier", SlintColors.IDENTIFIER),
            descriptor("color.settings.attribute.attribute", SlintColors.ATTRIBUTE),
            descriptor("color.settings.attribute.builtin.function", SlintColors.BUILTIN_FUNCTION),
            descriptor("color.settings.attribute.number", SlintColors.NUMBER),
            descriptor("color.settings.attribute.color.literal", SlintColors.COLOR_LITERAL),
            descriptor("color.settings.attribute.length.literal", SlintColors.LENGTH_LITERAL),
            descriptor("color.settings.attribute.duration.literal", SlintColors.DURATION_LITERAL),
            descriptor("color.settings.attribute.angle.literal", SlintColors.ANGLE_LITERAL),
            descriptor(
                "color.settings.attribute.relative.font.size.literal",
                SlintColors.RELATIVE_FONT_SIZE_LITERAL
            ),
            descriptor("color.settings.attribute.boolean.literal", SlintColors.BOOLEAN_LITERAL),
            descriptor("color.settings.attribute.alignment.literal", SlintColors.ALIGNMENT_LITERAL),
            descriptor("color.settings.attribute.builtin.type", SlintColors.BUILTIN_TYPE),
            descriptor("color.settings.attribute.type.name", SlintColors.TYPE_NAME),
            descriptor("color.settings.attribute.type.reference", SlintColors.TYPE_REFERENCE),
            descriptor("color.settings.attribute.field.name", SlintColors.FIELD_NAME),
            descriptor("color.settings.attribute.field.reference", SlintColors.FIELD_REFERENCE),
            descriptor("color.settings.attribute.function", SlintColors.FUNCTION),
            descriptor("color.settings.attribute.parameter", SlintColors.PARAMETER),
            descriptor("color.settings.attribute.brackets", SlintColors.BRACKETS),
            descriptor("color.settings.attribute.parentheses", SlintColors.PARENTHESES),
            descriptor("color.settings.attribute.braces", SlintColors.BRACES),
            descriptor("color.settings.attribute.comma", SlintColors.COMMA),
            descriptor("color.settings.attribute.operator", SlintColors.OPERATION_SIGN),
        )

        private val TAG_TO_DESCRIPTOR = mapOf(
            "type" to SlintColors.TYPE_NAME,
            "typeRef" to SlintColors.TYPE_REFERENCE,
            "builtin" to SlintColors.BUILTIN_TYPE,
            "builtinFunction" to SlintColors.BUILTIN_FUNCTION,
            "attribute" to SlintColors.ATTRIBUTE,
            "property" to SlintColors.FIELD_NAME,
            "reference" to SlintColors.FIELD_REFERENCE,
            "function" to SlintColors.FUNCTION,
            "parameter" to SlintColors.PARAMETER,
            "number" to SlintColors.NUMBER,
            "boolean" to SlintColors.BOOLEAN_LITERAL,
            "alignment" to SlintColors.ALIGNMENT_LITERAL,
            "color" to SlintColors.COLOR_LITERAL,
            "length" to SlintColors.LENGTH_LITERAL,
            "duration" to SlintColors.DURATION_LITERAL,
            "angle" to SlintColors.ANGLE_LITERAL,
            "fontSize" to SlintColors.RELATIVE_FONT_SIZE_LITERAL,
        )

        private val DEMO_TEXT = """
            |/* Slint color settings preview */
            |// A Slint project
            |import { <type>Button</type>, <type>VerticalBox</type> } from "std-widgets.slint";
            |
            |struct <type>Point</type> {
            |    <property>x</property>: <builtin>length</builtin>,
            |    <property>y</property>: <builtin>length</builtin>,
            |}
            |
            |export component <type>AppWindow</type> inherits <type>Window</type> {
            |    <attribute>@deprecated</attribute>("Use new-name instead")
            |    in-out property <<builtin>int</builtin>> <property>old-counter</property>: <number>42</number>;
            |
            |    in-out property <<builtin>int</builtin>> <property>counter</property>: <number>42</number>;
            |    property <<typeRef>Point</typeRef>> <property>position</property>;
            |    property <<builtin>bool</builtin>> <property>enabled</property>: <boolean>true</boolean>;
            |    property <<builtin>color</builtin>> <property>accent</property>: <color>#2379f4</color>;
            |    property <<builtin>length</builtin>> <property>spacing</property>: <length>8px</length>;
            |    property <<builtin>duration</builtin>> <property>animation-duration</property>: <duration>250ms</duration>;
            |    property <<builtin>angle</builtin>> <property>rotation</property>: <angle>45deg</angle>;
            |    property <<builtin>relative-font-size</builtin>> <property>font-scale</property>: <fontSize>1.2rem</fontSize>;
            |    callback <function>request-increase-value</function>(<parameter>step</parameter>: <builtin>int</builtin>);
            |
            |    function <function>format-counter</function>(<parameter>value</parameter>: <builtin>int</builtin>) -> <builtin>string</builtin> {
            |        return "Counter: \{value}";
            |    }
            |
            |    <type>VerticalBox</type> {
            |        spacing: <length>8px</length>;
            |
            |        <type>Text</type> {
            |            text: <builtinFunction>@tr</builtinFunction>("Counter: \{<reference>root.counter</reference>}");
            |            horizontal-alignment: <alignment>center</alignment>;
            |        }
            |
            |        <type>Button</type> {
            |            text: "Increase value";
            |            clicked => {
            |                <reference>root</reference>.<function>request-increase-value</function>(1);
            |            }
            |        }
            |    }
            |}
        """.trimMargin()
    }
}
