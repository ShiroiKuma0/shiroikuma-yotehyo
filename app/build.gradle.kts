import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.jetbrains.kotlin.konan.properties.Properties
import java.io.FileInputStream
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

plugins {
    alias(libs.plugins.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.detekt)
}

val keystorePropertiesFile: File = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(FileInputStream(keystorePropertiesFile))
}

fun hasSigningVars(): Boolean {
    return providers.environmentVariable("SIGNING_KEY_ALIAS").orNull != null
            && providers.environmentVariable("SIGNING_KEY_PASSWORD").orNull != null
            && providers.environmentVariable("SIGNING_STORE_FILE").orNull != null
            && providers.environmentVariable("SIGNING_STORE_PASSWORD").orNull != null
}

// The fork version: "<upstream VERSION_NAME>+<pin>+<NNN>".
// - The pin names the upstream commit `custom` is rebased on (the merge base with the mirror branch
//   `main`): "<committer date>.<HH-mm>.g<first 8 of the sha>", in UTC (git-versioning skill).
// - NNN is BUILD_NUMBER, zero-padded to three digits in the NAME only, so APK files, tags and release
//   titles sort in build order. It starts again at +000 on every new base.
// - The version code is the plain number FORK_VERSION_CODE: one higher with every build, never reset
//   and computed from nothing. buildFoss raises both in gradle.properties.
fun gitOut(vararg args: String): String? = try {
    val process = ProcessBuilder("git", *args).directory(rootDir).redirectErrorStream(true).start()
    val out = process.inputStream.bufferedReader().readText().trim()
    if (process.waitFor() == 0 && out.isNotEmpty()) out else null
} catch (_: Exception) {
    null
}

val forkUpstreamPin: String = run {
    val base = gitOut("merge-base", "HEAD", "main") ?: return@run ""
    val epoch = gitOut("show", "-s", "--format=%ct", base)?.toLongOrNull() ?: return@run ""
    val stamp = Instant.ofEpochSecond(epoch).atZone(ZoneOffset.UTC)
        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd.HH-mm"))
    "+$stamp.g${base.take(8)}"
}
val forkBuildNumber = project.property("BUILD_NUMBER").toString().trim().toInt()
val forkVersionName = "${project.property("VERSION_NAME")}$forkUpstreamPin+${"%03d".format(forkBuildNumber)}"
val forkVersionCode = project.property("FORK_VERSION_CODE").toString().trim().toInt()
val forkArchiveName = "shiroikuma-yotehyo_$forkVersionName"

base {
    archivesName = forkArchiveName
}

android {
    compileSdk = project.libs.versions.app.build.compileSDKVersion.get().toInt()

    defaultConfig {
        applicationId = project.property("APP_ID").toString()
        minSdk = project.libs.versions.app.build.minimumSDK.get().toInt()
        targetSdk = project.libs.versions.app.build.targetSDK.get().toInt()
        versionCode = forkVersionCode
        versionName = forkVersionName
        vectorDrawables.useSupportLibrary = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        ksp {
            arg("room.schemaLocation", "$projectDir/schemas")
        }
    }

    signingConfigs {
        if (keystorePropertiesFile.exists()) {
            register("release") {
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
            }
        } else if (hasSigningVars()) {
            register("release") {
                keyAlias = providers.environmentVariable("SIGNING_KEY_ALIAS").get()
                keyPassword = providers.environmentVariable("SIGNING_KEY_PASSWORD").get()
                storeFile = file(providers.environmentVariable("SIGNING_STORE_FILE").get())
                storePassword = providers.environmentVariable("SIGNING_STORE_PASSWORD").get()
            }
        } else {
            logger.warn("Warning: No signing config found. Build will be unsigned.")
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    // The languages the in-app picker offers: one per values-<language> directory, as BCP 47 tags.
    defaultConfig {
        val localeDir = Regex("^values-([a-z]{2,3})(?:-r([A-Z]{2}))?$")
        val bcpDir = Regex("^values-b\\+(.+)$")
        val tags = file("src/main/res").listFiles().orEmpty().mapNotNull { dir ->
            localeDir.find(dir.name)?.let { m ->
                m.groupValues[1] + if (m.groupValues[2].isEmpty()) "" else "-" + m.groupValues[2]
            } ?: bcpDir.find(dir.name)?.groupValues?.get(1)?.replace('+', '-')
        }.sorted()
        buildConfigField("String", "APP_LOCALES", "\"${(listOf("en") + tags).joinToString(",")}\"")
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (keystorePropertiesFile.exists() || hasSigningVars()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    flavorDimensions.add("variants")
    productFlavors {
        register("foss")
        register("gplay")
    }

    sourceSets {
        getByName("main").java.directories.add("src/main/kotlin")
    }

    compileOptions {
        val currentJavaVersionFromLibs = JavaVersion.valueOf(libs.versions.app.build.javaVersion.get().toString())
        sourceCompatibility = currentJavaVersionFromLibs
        targetCompatibility = currentJavaVersionFromLibs
    }

    dependenciesInfo {
        includeInApk = false
    }

    androidResources {
        @Suppress("UnstableApiUsage")
        generateLocaleConfig = true
    }

    tasks.withType<KotlinCompile> {
        compilerOptions.jvmTarget.set(
            JvmTarget.fromTarget(project.libs.versions.app.build.kotlinJVMTarget.get())
        )
    }

    namespace = project.property("APP_NAMESPACE").toString()

    lint {
        checkReleaseBuilds = false
        abortOnError = true
        warningsAsErrors = false
        baseline = file("lint-baseline.xml")
        lintConfig = rootProject.file("lint.xml")
    }

    bundle {
        language {
            enableSplit = false
        }
    }
}

detekt {
    baseline = file("detekt-baseline.xml")
    config.setFrom("$rootDir/detekt.yml")
    buildUponDefaultConfig = true
    allRules = false
}

tasks.register("buildFoss") {
    description = "Build the signed foss release APK, copy it to ~/tmp, and raise BUILD_NUMBER and FORK_VERSION_CODE."
    dependsOn("assembleFossRelease")
    doLast {
        val outputDir = layout.buildDirectory.dir("outputs/apk/foss/release").get().asFile
        val apk = outputDir.listFiles { _, name -> name.startsWith(forkArchiveName) && name.endsWith(".apk") }
            ?.singleOrNull() ?: throw GradleException("No single APK of $forkVersionName in $outputDir")
        val targetDir = File(System.getProperty("user.home"), "tmp")
        targetDir.mkdirs()
        val targetFile = File(targetDir, "$forkArchiveName.apk")
        if (targetFile.exists()) throw GradleException("$targetFile exists already; a build never overwrites an older one")
        apk.copyTo(targetFile)
        println("\u001b[1;36m>>> ~/tmp/${targetFile.name}\u001b[0m")
        println("\u001b[1;36m>>> versionCode $forkVersionCode\u001b[0m")

        // Raise both numbers for the next build. They are plain integers on disk.
        val propsFile = rootProject.file("gradle.properties")
        propsFile.writeText(
            propsFile.readText()
                .replace(Regex("(?m)^BUILD_NUMBER=.*$"), "BUILD_NUMBER=${forkBuildNumber + 1}")
                .replace(Regex("(?m)^FORK_VERSION_CODE=.*$"), "FORK_VERSION_CODE=${forkVersionCode + 1}")
        )
        println("\u001b[1;36m>>> Next build: +${"%03d".format(forkBuildNumber + 1)}, versionCode ${forkVersionCode + 1}\u001b[0m")
    }
}

dependencies {
    implementation(libs.fossify.commons)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.documentfile)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.androidx.print)
    implementation(libs.bundles.room)
    implementation(libs.androidx.work.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.core)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.rules)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.ext.truth)
    ksp(libs.androidx.room.compiler)
    detektPlugins(libs.compose.detekt)
}
