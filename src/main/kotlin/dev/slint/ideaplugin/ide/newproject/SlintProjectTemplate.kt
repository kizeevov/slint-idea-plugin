package dev.slint.ideaplugin.ide.newproject

import com.intellij.openapi.application.runWriteAction
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.openapi.vfs.VirtualFile
import java.io.IOException

object SlintProjectTemplate {

    private const val RESOURCE_DIR = "/projectTemplates/slint"
    private const val PACKAGE_NAME_PLACEHOLDER = "{{PACKAGE_NAME}}"

    private val RUST_KEYWORDS = setOf(
        "as", "break", "const", "continue", "crate", "else", "enum", "extern", "false", "fn",
        "for", "if", "impl", "in", "let", "loop", "match", "mod", "move", "mut", "pub", "ref",
        "return", "self", "static", "struct", "super", "trait", "true", "type", "unsafe", "use",
        "where", "while", "async", "await", "dyn", "abstract", "become", "box", "do", "final",
        "macro", "override", "priv", "typeof", "unsized", "virtual", "yield", "try", "union",
    )

    private data class TemplateFile(val resourceName: String, val targetPath: String)

    private val TEMPLATE_FILES = listOf(
        TemplateFile("cargo.toml", "Cargo.toml"),
        TemplateFile("build.rs", "build.rs"),
        TemplateFile("slint-project.json", "slint-project.json"),
        TemplateFile("main.rs", "src/main.rs"),
        TemplateFile("app-window.slint", "ui/app-window.slint"),
        TemplateFile("gitignore", ".gitignore"),
        TemplateFile("cargo-config.toml", ".cargo/config.toml"),
    )

    fun generate(baseDir: VirtualFile, projectName: String) {
        val packageName = toPackageName(projectName)
        runWriteAction {
            try {
                for (templateFile in TEMPLATE_FILES) {
                    val content = readTemplate(templateFile.resourceName)
                        .replace(PACKAGE_NAME_PLACEHOLDER, packageName)
                    val target = getOrCreateFile(baseDir, templateFile.targetPath)
                    VfsUtil.saveText(target, content)
                }
            } catch (e: IOException) {
                throw IllegalStateException("Failed to create a Slint project in ${baseDir.path}", e)
            }
        }
    }

    fun toPackageName(projectName: String): String {
        val sanitized = projectName
            .trim()
            .lowercase()
            .replace(Regex("[^a-z0-9_-]+"), "_")
            .trim('_', '-')
        return when {
            sanitized.isEmpty() -> "slint_app"
            sanitized.first().isDigit() -> "app_$sanitized"
            sanitized in RUST_KEYWORDS -> "${sanitized}_app"
            else -> sanitized
        }
    }

    private fun readTemplate(resourceName: String): String =
        checkNotNull(SlintProjectTemplate::class.java.getResourceAsStream("$RESOURCE_DIR/$resourceName")) {
            "Slint project template resource '$resourceName' is missing"
        }.bufferedReader(Charsets.UTF_8).use { it.readText() }

    private fun getOrCreateFile(baseDir: VirtualFile, path: String): VirtualFile {
        val segments = path.split('/')
        var directory = baseDir
        for (segment in segments.dropLast(1)) {
            directory = directory.findChild(segment) ?: directory.createChildDirectory(this, segment)
        }
        val fileName = segments.last()
        return directory.findChild(fileName) ?: directory.createChildData(this, fileName)
    }
}
