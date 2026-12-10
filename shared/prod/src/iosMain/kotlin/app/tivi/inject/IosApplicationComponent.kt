// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import app.tivi.core.analytics.Analytics
import app.tivi.data.traktauth.TraktLoginAction
import app.tivi.data.traktauth.TraktOAuthInfo
import app.tivi.data.traktauth.TraktRefreshTokenAction
import app.tivi.util.SetCrashReportingEnabledAction
import dev.zacsweers.metro.DependencyGraph
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@ApplicationScope
abstract class IosApplicationComponent :
  SharedApplicationComponent,
  ProdApplicationComponent {
  abstract val homeUiControllerComponentFactory: HomeUiControllerComponent.Factory

  protected abstract val traktLoginActionProvider: (TraktOAuthInfo) -> TraktLoginAction

  @DependencyGraph.Factory
  fun interface Factory {
    fun create(@dev.zacsweers.metro.Provides analytics: Analytics, @dev.zacsweers.metro.Provides traktRefreshTokenActionProvider: (TraktOAuthInfo) -> TraktRefreshTokenAction, @dev.zacsweers.metro.Provides traktLoginActionProvider: (TraktOAuthInfo) -> TraktLoginAction, @dev.zacsweers.metro.Provides setCrashReportingEnabledAction: SetCrashReportingEnabledAction): IosApplicationComponent
  }

  @Provides
  @ApplicationScope
  fun provideLoginToTraktInteractor(info: TraktOAuthInfo): TraktLoginAction {
    return traktLoginActionProvider(info)
  }

  companion object
}
