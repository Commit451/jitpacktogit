package com.commit451.jitpacktogit

import org.gradle.testfixtures.ProjectBuilder
import org.gradle.testkit.runner.GradleRunner
import org.gradle.testkit.runner.TaskOutcome
import org.junit.Assert
import org.junit.Test
import java.io.File

/**
 * Test the integration
 * @see <a href="https://docs.gradle.org/current/userguide/custom_plugins.html#sec:writing_tests_for_your_plugin">https://docs.gradle.org/current/userguide/custom_plugins.html#sec:writing_tests_for_your_plugin</a>
 */
class IntegrationTest {

    val integrationRoot = File("src/test/integration")

    @Test
    fun pluginFoundTest() {
        val project = ProjectBuilder.builder().build()
        project.pluginManager.apply("com.commit451.jitpacktogit")
        val task = project.tasks.getByName("jitpacktogit")
        Assert.assertTrue(task is JitPackToGitTask)
    }

    @Test
    fun configurationContainersRemainSeparateTest() {
        val project = ProjectBuilder.builder().build()
        project.configurations.create("fixture")
        project.dependencies.add("fixture", "com.github.Commit451:ResourcesPoet:1.1.1")
        project.buildscript.configurations.create("scriptFixture")
        project.buildscript.dependencies.add("scriptFixture", "com.github.aurae:retrofit-logansquare:1.4.1")
        val originalConfigurations = project.configurations.names.toSet()

        val result = JitPackToGit.run(project, false)

        Assert.assertEquals(originalConfigurations, project.configurations.names.toSet())
        Assert.assertEquals(
                setOf("https://github.com/Commit451/ResourcesPoet", "https://github.com/aurae/retrofit-logansquare"),
                result.jitPackUrls.map { it.url }.toSet())
    }

    @Test
    fun integrationTests() {

        val runner = GradleRunner.create()
                .withProjectDir(integrationRoot)
                .withPluginClasspath()
                .withArguments("jitpacktogit", "-Dverbose=true", "--stacktrace", "--warning-mode", "all")

        val result = runner.build()
        System.out.println(result.output)
        Assert.assertTrue(result.output.contains("ResourcesPoet"))
        Assert.assertEquals(TaskOutcome.SUCCESS, result.task(":jitpacktogit")?.outcome)
        Assert.assertTrue(result.output.contains("com.github.Commit451:ResourcesPoet:1.1.1 -> https://github.com/Commit451/ResourcesPoet"))
        Assert.assertTrue(result.output.contains("com.github.aurae:retrofit-logansquare:1.4.1 -> https://github.com/aurae/retrofit-logansquare"))
    }
}