package live.umi.pirouette.convention

import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.dokka.gradle.DokkaExtension

public open class PirouetteStandardPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit  = with(target) {
        configure<JavaPluginExtension> {
            withSourcesJar()
            targetCompatibility = JavaVersion.VERSION_25
            sourceCompatibility = JavaVersion.VERSION_25
        }

        dependencies {

        }

        afterEvaluate {

        }
    }

    internal fun DokkaExtension.applyDokkaOptions(project: Project) {
        moduleName.set("pirouette-${project.name}")
        dokkaSourceSets.configureEach {
            jdkVersion.set(25)
            suppressGeneratedFiles.set(true)
            displayName.set("pirouette-${project.name}")
        }
    }
}