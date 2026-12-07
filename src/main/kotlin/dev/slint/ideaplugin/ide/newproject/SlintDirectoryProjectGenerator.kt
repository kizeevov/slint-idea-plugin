package dev.slint.ideaplugin.ide.newproject

import com.intellij.openapi.module.Module
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.platform.DirectoryProjectGeneratorBase
import com.intellij.platform.GeneratorPeerImpl
import com.intellij.platform.ProjectGeneratorPeer
import dev.slint.ideaplugin.SlintBundle
import dev.slint.ideaplugin.SlintIcons
import javax.swing.JPanel

object SlintProjectSettings

class SlintDirectoryProjectGenerator : DirectoryProjectGeneratorBase<SlintProjectSettings>() {

    override fun getName(): String = SlintBundle.message("new.project.generator.name")

    override fun getLogo() = SlintIcons.SLINT

    override fun getDescription(): String = SlintBundle.message("new.project.generator.description")

    override fun createPeer(): ProjectGeneratorPeer<SlintProjectSettings> =
        GeneratorPeerImpl(SlintProjectSettings, JPanel())

    override fun generateProject(
        project: Project,
        baseDir: VirtualFile,
        settings: SlintProjectSettings,
        module: Module,
    ) {
        SlintProjectTemplate.generate(baseDir, baseDir.name)
    }
}
