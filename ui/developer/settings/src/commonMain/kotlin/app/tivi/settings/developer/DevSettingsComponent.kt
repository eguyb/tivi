// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.settings.developer

import app.tivi.inject.ActivityScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides

interface DevSettingsComponent {
  @IntoSet
  @Provides
  @ActivityScope
  fun bindDevSettingsPresenterFactory(factory: DevSettingsUiPresenterFactory): Presenter.Factory = factory

  @IntoSet
  @Provides
  @ActivityScope
  fun bindDevSettingsUiFactoryFactory(factory: DevSettingsUiFactory): Ui.Factory = factory
}
