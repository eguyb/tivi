// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import app.tivi.home.TiviUiViewController
import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides
import platform.UIKit.UIViewController

@ActivityScope
@GraphExtension
abstract class HomeUiControllerComponent : ProdUiComponent {
  abstract val applicationComponent: IosApplicationComponent

  @GraphExtension.Factory
  fun interface Factory {
    fun create(): HomeUiControllerComponent
  }

  abstract val uiViewControllerFactory: () -> UIViewController

  @Provides
  @ActivityScope
  fun uiViewController(bind: TiviUiViewController): UIViewController = bind()

  companion object {
    fun create(applicationComponent: IosApplicationComponent): HomeUiControllerComponent = applicationComponent.homeUiControllerComponentFactory.create()
  }
}
