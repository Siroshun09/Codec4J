plugins {
    alias(libs.plugins.mavenCentralPortal)
    // Applied in the modules: loaded here once, so that the modules share the plugin classes (and Spotless' build service)
    alias(libs.plugins.javaLib) apply false
    alias(libs.plugins.jcommon) apply false
}

centralPortal { modules(":codec4j-api", ":codec4j-io-base64", ":codec4j-io-gson", ":codec4j-io-gzip", ":codec4j-io-memory", ":codec4j-io-yaml") }
