package com.commit451.jitpacktogit

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Behold the plugin
 */
class JitPackToGitPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        project.tasks.register("jitpacktogit", JitPackToGitTask::class.java)
    }
}
