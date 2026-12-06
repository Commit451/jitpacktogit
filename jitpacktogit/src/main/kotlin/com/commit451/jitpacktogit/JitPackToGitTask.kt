package com.commit451.jitpacktogit

import org.gradle.api.DefaultTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction

/**
 * The task that actually converts things
 */
open class JitPackToGitTask : DefaultTask() {

    // Capture during configuration; Task.getProject() is deprecated in task actions.
    private val targetProject = project

    init {
        description = "Shows your JitPack dependencies as their Git URLs"
        group = "Help"
    }

    @get:Input
    var verbose = false

    @TaskAction
    fun jitpacktogit() {
        targetProject.evaluationDependsOnChildren()
        val result = JitPackToGit.run(targetProject, verbose())

        if (result.jitPackUrls.isEmpty()) {
            System.out.println("\nNo JitPack URLs found in project")
        } else {
            System.out.println("\nJitPack URLs:\n")
            for (dependencyResult in result.jitPackUrls) {
                System.out.println("${dependencyResult.dependency.asColonThing()} -> ${dependencyResult.url}")
            }
        }
    }

    fun verbose(): Boolean {
        val value = System.getProperty("verbose", verbose.toString())
        return value.toBoolean()
    }
}