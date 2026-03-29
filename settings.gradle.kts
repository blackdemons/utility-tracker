rootProject.name = "utility-tracker"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

include(":core:domain")
include(":core:data")
include(":core:common")
include(":app-console")