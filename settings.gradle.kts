import org.gradle.kotlin.dsl.maven
import org.gradle.kotlin.dsl.mavenCentral
import org.gradle.kotlin.dsl.repositories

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
        maven { url = uri("'https://maven-other.tuya.com/repository/maven-releases/") }
        maven { url = uri("https://maven-other.tuya.com/repository/maven-commercial-releases/") }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        jcenter()
        maven { url = uri("https://maven-other.tuya.com/repository/maven-releases/") }
        maven { url = uri("https://maven-other.tuya.com/repository/maven-commercial-releases/") }
        maven { url = uri("https://jitpack.io") }
        google()
        mavenCentral()
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        maven { url = uri("https://central.maven.org/maven2/") }
        maven { url = uri("https://oss.sonatype.org/content/repositories/snapshots/") }
        maven { url = uri("https://developer.huawei.com/repo/") }

        // 添加 pre maven 源
        maven { url = uri("https://maven.tuya-inc.top/repository/maven-android-pre/") }
        maven {
            url = uri("https://maven.tuya-inc.top/nexus/content/repositories/releases/")
            mavenContent {
                releasesOnly()
            }
        }
    }



//        configurations.all {
//            // i.e use google geofence in demo project
//            exclude(group = "com.thingclips.smart", module = "thingsmart-geofence-huawei")
//            exclude(group = "com.thingclips.smart", module = "thingplugin-annotation")
//            exclude(group = "com.thingclips.android.module", module = "thingmodule-annotation")
//            exclude(group = "com.thingclips.smart", module = "thingsmart-modularCampAnno")
//            resolutionStrategy.cacheChangingModulesFor(0, "seconds")
//        }
//
//
//    tasks.register<Delete>("clean") {
//        delete(rootProject.buildDir)
//    }

}

rootProject.name = "LockTuya"
include(":app")


