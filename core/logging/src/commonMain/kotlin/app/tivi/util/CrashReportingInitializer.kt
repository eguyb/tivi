// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.util

import app.tivi.appinitializers.AppInitializer
import app.tivi.inject.ApplicationCoroutineScope
import app.tivi.settings.TiviPreferences
import kotlinx.coroutines.CoroutineScope
import me.tatarka.inject.annotations.Inject

@Inject
class CrashReportingInitializer(
  private val preferences: Lazy<TiviPreferences>,
  private val action: Lazy<SetCrashReportingEnabledAction>,
  @ApplicationCoroutineScope private val scope: CoroutineScope,
) : AppInitializer {
  override fun initialize() {
    scope.launchOrThrow {
      preferences.value.reportAppCrashes.flow
        .collect { action.value(it) }
    }
  }
}
