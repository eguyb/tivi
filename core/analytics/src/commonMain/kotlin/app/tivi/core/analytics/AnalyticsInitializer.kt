// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.core.analytics

import app.tivi.appinitializers.AppInitializer
import app.tivi.inject.ApplicationCoroutineScope
import app.tivi.settings.TiviPreferences
import app.tivi.util.launchOrThrow
import dev.zacsweers.metro.Inject
import kotlinx.coroutines.CoroutineScope

@Inject
class AnalyticsInitializer(
  private val preferences: Lazy<TiviPreferences>,
  private val analytics: Lazy<Analytics>,
  @ApplicationCoroutineScope private val scope: CoroutineScope,
) : AppInitializer {
  override fun initialize() {
    scope.launchOrThrow {
      preferences.value.reportAnalytics.flow
        .collect { enabled -> analytics.value.setEnabled(enabled) }
    }
  }
}
