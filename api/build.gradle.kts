plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests { junit(libs.junit.bom) }

publication {
    description = "A library that provides the simple type-safe codec system."
    github("Siroshun09/Codec4J")
    apache2()
    developer("Siroshun09")
}

dependencies {
    compileOnlyApi(libs.annotations)
    api(libs.jfun.function)
    api(libs.jfun.result)
    testImplementation(libs.jfun.result.assertion)
    testImplementation(projects.codec4jTestHelper)
}
