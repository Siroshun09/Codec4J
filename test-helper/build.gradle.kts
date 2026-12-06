plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    compileOnlyApi(libs.annotations)
    api(libs.jfun.function)
    api(libs.jfun.result)
    api(projects.codec4jApi)
    api(projects.codec4jIoMemory)
    api(libs.jfun.result.assertion)
    api(platform(libs.junit.bom))
    api(libs.junit.jupiter)
}
