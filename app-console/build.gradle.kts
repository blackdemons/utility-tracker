plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:data"))
    implementation(libs.kotlinx.datetime)
    implementation(libs.koin.core)
    implementation(libs.slf4j.nop)
}

application {
    mainClass.set("MainKt")
}

tasks.withType<JavaExec> {
    jvmArgs("-Dfile.encoding=UTF-8")
    jvmArgs("-Dstdout.encoding=UTF-8")
}