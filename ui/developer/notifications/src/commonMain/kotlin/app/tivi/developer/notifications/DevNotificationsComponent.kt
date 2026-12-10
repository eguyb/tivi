// Copyright 2024, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.developer.notifications

import app.tivi.inject.ActivityScope
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.ui.Ui
import dev.zacsweers.metro.IntoSet
import dev.zacsweers.metro.Provides

interface DevNotificationsComponent {
  @IntoSet
  @Provides
  @ActivityScope
  fun bindDevNotificationsPresenterFactory(factory: DevNotificationsPresenterFactory): Presenter.Factory = factory

  @IntoSet
  @Provides
  @ActivityScope
  fun bindDevNotificationsUiFactoryFactory(factory: DevNotificationsUiFactory): Ui.Factory = factory
}
