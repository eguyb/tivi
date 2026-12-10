// Copyright 2026, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.gradle

import org.gradle.api.Project
import org.gradle.kotlin.dsl.withGroovyBuilder

fun Project.configureMetro() {
  pluginManager.apply("dev.zacsweers.metro")
  // Configured dynamically: Metro's Gradle plugin is built with Kotlin 2.2 metadata, which
  // Gradle 8.x's embedded Kotlin compiler (used for build-logic) can't read.
  extensions.getByName("metro").withGroovyBuilder {
    "interop" {
      // Let Metro read kotlin-inject's annotations, so sources keep compiling unchanged
      "includeKotlinInject"()
    }
  }
}
