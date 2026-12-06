plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests { junit(libs.junit.bom) }

publication {
    description = "Codec4J: YAML support using SnakeYAML."
    github("Siroshun09/Codec4J")
    apache2()
    developer("Siroshun09")
}

dependencies {
    compileOnlyApi(libs.annotations)
    api(libs.jfun.function)
    api(libs.jfun.result)
    testImplementation(libs.jfun.result.assertion)
    api(projects.codec4jApi)
    api(libs.snakeyaml)
    testImplementation(projects.codec4jTestHelper)
}
