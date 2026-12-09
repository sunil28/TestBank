pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TestBank"

include(
    ":app",
    ":core:common",
    ":core:ui",
    ":core:network",
    ":feature:login:domain",
    ":feature:login:data",
    ":feature:login:ui",
    ":feature:customer:domain",
    ":feature:customer:data",
    ":feature:home:domain",
    ":feature:home:data",
    ":feature:home:ui",
    ":feature:profile:domain",
    ":feature:profile:ui",
    ":feature:payments:ui",
    ":feature:cards:ui",
)
