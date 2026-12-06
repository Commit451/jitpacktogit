plugins {
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.dependencyVersions)
}

// Preserve the existing Javadoc options on the supported build JDK.
allprojects {
    tasks.withType<Javadoc>().configureEach {
        (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
    }
}