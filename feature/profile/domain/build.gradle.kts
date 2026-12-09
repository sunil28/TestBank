plugins {
    id("java-library")
    alias(libs.plugins.kotlin.jvm)
}

dependencies {
    api(project(":core:common"))
    api(project(":feature:login:domain"))
    api(project(":feature:customer:domain"))
}
