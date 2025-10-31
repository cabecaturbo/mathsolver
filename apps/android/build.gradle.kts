buildscript {
  dependencies {
    classpath("com.android.tools.build:gradle:8.6.1")
    classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.24")
  }
}

allprojects {
  tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
      jvmTarget = "17"
      freeCompilerArgs = freeCompilerArgs + listOf("-Xjvm-default=all")
    }
  }
}

tasks.register("clean", Delete::class) {
  delete(rootProject.buildDir)
}


