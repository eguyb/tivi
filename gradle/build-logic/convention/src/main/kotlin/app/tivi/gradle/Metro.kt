// Copyright 2026, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.gradle

import org.gradle.api.Project

fun Project.configureMetro() {
  // Applied by id: Metro's Gradle plugin is built with Kotlin 2.2 metadata, which Gradle 8.x's
  // embedded Kotlin compiler (used for build-logic) can't read, so build-logic doesn't link it.
  pluginManager.apply("dev.zacsweers.metro")
}
