// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.settings

import app.tivi.inject.ActivityScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides

interface SettingsComponent {
  @IntoSet
  @Provides
  @ActivityScope
  fun bindSettingsPresenterFactory(factory: SettingsUiPresenterFactory): Presenter.Factory = factory

  @IntoSet
  @Provides
  @ActivityScope
  fun bindSettingsUiFactoryFactory(factory: SettingsUiFactory): Ui.Factory = factory
}
