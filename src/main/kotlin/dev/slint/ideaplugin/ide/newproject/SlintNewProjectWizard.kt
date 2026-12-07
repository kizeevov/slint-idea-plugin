package dev.slint.ideaplugin.ide.newproject

import com.intellij.ide.util.projectWizard.WizardContext
import com.intellij.ide.wizard.AbstractNewProjectWizardStep
import com.intellij.ide.wizard.NewProjectWizardStep
import com.intellij.ide.wizard.language.LanguageGeneratorNewProjectWizard
import com.intellij.openapi.module.GeneralModuleType
import com.intellij.openapi.module.ModuleTypeManager
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.io.FileUtil
import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.ui.dsl.builder.Panel
import dev.slint.ideaplugin.SlintBundle
import dev.slint.ideaplugin.SlintIcons

class SlintNewProjectWizard : LanguageGeneratorNewProjectWizard {

    override val name: String = SlintBundle.message("new.project.generator.name")

    override val icon = SlintIcons.SLINT

    override val ordinal: Int = 950

    override fun isEnabled(context: WizardContext): Boolean = context.isCreatingNewProject

    override fun createStep(parent: NewProjectWizardStep): NewProjectWizardStep = Step(parent)

    private class Step(parent: NewProjectWizardStep) : AbstractNewProjectWizardStep(parent) {

        override fun setupUI(builder: Panel) {
            builder.row {
                comment(SlintBundle.message("new.project.generator.description"))
            }
        }

        override fun setupProject(project: Project) {
            val moduleType = ModuleTypeManager.getInstance().findByID(GeneralModuleType.TYPE_ID)
            val moduleBuilder = moduleType.createModuleBuilder()
            @Suppress("DEPRECATION")
            val moduleModel = context.getUserData(NewProjectWizardStep.MODIFIABLE_MODULE_MODEL_KEY)
            moduleBuilder.commit(project, moduleModel).firstOrNull() ?: return

            val baseDir = LocalFileSystem.getInstance()
                .refreshAndFindFileByPath(FileUtil.toSystemIndependentName(context.projectFileDirectory)) ?: return
            SlintProjectTemplate.generate(baseDir, project.name)
        }
    }
}
