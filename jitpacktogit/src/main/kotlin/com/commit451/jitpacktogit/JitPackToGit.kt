package com.commit451.jitpacktogit

import org.gradle.api.Project

/**
 * Does the work
 */
object JitPackToGit {

    fun run(project: Project, verbose: Boolean): Result {
        // Gradle 9 forbids adding existing configurations to another container.
        val configurations = project.configurations.toList() + project.buildscript.configurations.toList()

        val dependencies = configurations
                .flatMap {
                    it.allDependencies
                }
                .toMutableSet()
        for (subProject in project.allprojects) {
            //add all subproject configurations
            for (configuration in subProject.configurations) {
                dependencies.addAll(configuration.allDependencies)
            }
            if (verbose) {
                System.out.println("adding configs for subproject ${subProject.name}")
            }
        }

        if (verbose) {
            for (configuration in configurations) {
                System.out.println("Configuration: ${configuration.name}")
                for (dependency in configuration.allDependencies) {
                    System.out.println("Dependency: ${dependency.asHumanReadable()}")
                }
            }
        }

        if (verbose) {
            for (dependency in dependencies) {
                System.out.println(dependency.asHumanReadable())
            }
        }

        val result = Result()

        for (dependency in dependencies) {
            val group = dependency.group
            if (group != null) {
                val url = Resolver.resolveToUrl(group, dependency.name)
                url?.let {
                    result.jitPackUrls.add(DependencyResult(it, dependency))
                }
            }
        }
        return result
    }
}