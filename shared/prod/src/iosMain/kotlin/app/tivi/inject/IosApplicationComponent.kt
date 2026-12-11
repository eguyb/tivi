// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import app.tivi.core.analytics.Analytics
import app.tivi.data.traktauth.TraktLoginAction
import app.tivi.data.traktauth.TraktOAuthInfo
import app.tivi.data.traktauth.TraktRefreshTokenAction
import app.tivi.util.SetCrashReportingEnabledAction
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides

@DependencyGraph
@ApplicationScope
abstract class IosApplicationComponent :
  SharedApplicationComponent,
  ProdApplicationComponent {
  abstract val homeUiControllerComponentFactory: HomeUiControllerComponent.Factory

  @Named("IosApplicationComponent.traktLoginActionProvider")
  protected abstract val traktLoginActionProvider: (TraktOAuthInfo) -> TraktLoginAction

  @DependencyGraph.Factory
  fun interface Factory {
    fun create(@Provides analytics: Analytics, @Provides traktRefreshTokenActionProvider: (TraktOAuthInfo) -> TraktRefreshTokenAction, @Provides @Named("IosApplicationComponent.traktLoginActionProvider") traktLoginActionProvider: (TraktOAuthInfo) -> TraktLoginAction, @Provides setCrashReportingEnabledAction: SetCrashReportingEnabledAction): IosApplicationComponent
  }

  @Provides
  @ApplicationScope
  fun provideLoginToTraktInteractor(info: TraktOAuthInfo): TraktLoginAction {
    return traktLoginActionProvider(info)
  }

  companion object
}
