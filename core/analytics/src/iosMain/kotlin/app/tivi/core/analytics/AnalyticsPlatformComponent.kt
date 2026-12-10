// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.core.analytics

import app.tivi.inject.ApplicationScope

actual interface AnalyticsPlatformComponent {
  @get:ApplicationScope
  val analytics: Analytics
}
