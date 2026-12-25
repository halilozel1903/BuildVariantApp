pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
        // The Huawei libraries, which only the huawei flavor uses.
        exclusiveContent {
            forRepository { maven("https://developer.huawei.com/repo/") }
            filter { includeGroupByRegex("com\\.huawei\\..*") }
        }
    }
}

rootProject.name = "BuildVariantApp"

include(":app")
