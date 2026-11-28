plugins {
    alias(libs.plugins.anihyou.feature)
}

val appPackageName = rootProject.extra["appPackageName"] as String

val versionFile = rootProject.file("version.kt")
val versionSource = versionFile.readText()

fun readVersionConstant(name: String): String {
    val declaration = Regex("""const val $name\s*=\s*("[^"]*"|\d+)""")
        .find(versionSource)
        ?: error("Missing $name in ${versionFile.path}")
    return declaration.groupValues[1].removeSurrounding("\"")
}

val appVersionCode = readVersionConstant("CODE")
val appVersionName = readVersionConstant("NAME")

android {
    namespace = "$appPackageName.feature.settings"

    buildFeatures {
        buildConfig = true
    }

    buildTypes.all {
        buildConfigField("int", "VERSION_CODE", appVersionCode)
        buildConfigField("String", "VERSION_NAME", "\"$appVersionName\"")
    }
}

dependencies {
    implementation(project(":feature:worker"))

    implementation(libs.androidx.work.runtime)
    implementation(libs.accompanist.permissions)
}
