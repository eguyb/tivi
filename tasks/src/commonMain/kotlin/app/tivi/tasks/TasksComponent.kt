// Copyright 2020, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.tasks

import app.tivi.appinitializers.AppInitializer
import app.tivi.inject.ApplicationScope
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides

interface TasksComponent : TasksPlatformComponent {
  @ApplicationScope
  @Provides
  @IntoSet
  fun provideShowTasksInitializer(bind: TasksInitializer): AppInitializer = bind
}

expect interface TasksPlatformComponent
