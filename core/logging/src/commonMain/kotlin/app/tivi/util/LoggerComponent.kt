// Copyright 2022, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.util

import app.tivi.appinitializers.AppInitializer
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides

expect interface LoggerPlatformComponent

interface LoggerComponent : LoggerPlatformComponent {
  @Provides
  @IntoSet
  fun provideCrashReportingInitializer(impl: CrashReportingInitializer): AppInitializer = impl

  @Provides
  @IntoSet
  fun provideKermitInitializer(impl: KermitInitializer): AppInitializer = impl
}
