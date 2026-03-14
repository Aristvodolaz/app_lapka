pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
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

rootProject.name = "Lapka"

include(":app")
include(":base")

// Core modules
include(":core:core-model")
include(":core:core-network")
include(":core:core-database")
include(":core:core-ui")
include(":core:core-navigation")

// Feature modules
include(":feature:feature-login")
include(":feature:feature-feed")
include(":feature:feature-animal")
include(":feature:feature-profile")
