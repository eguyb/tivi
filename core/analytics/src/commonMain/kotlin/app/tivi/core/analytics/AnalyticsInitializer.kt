// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.core.analytics

import app.tivi.appinitializers.AppInitializer
import app.tivi.inject.ApplicationCoroutineScope
import app.tivi.settings.TiviPreferences
import app.tivi.util.launchOrThrow
import kotlinx.coroutines.CoroutineScope
import me.tatarka.inject.annotations.Inject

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
