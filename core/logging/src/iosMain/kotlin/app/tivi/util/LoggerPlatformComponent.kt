// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.util

import app.tivi.appinitializers.AppInitializer
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides

actual interface LoggerPlatformComponent {
  val setCrashReportingEnabledAction: SetCrashReportingEnabledAction

  @Provides
  @IntoSet
  fun provideCrashlyticsIosInitializer(): AppInitializer = CrashlyticsIosInitializer
}
