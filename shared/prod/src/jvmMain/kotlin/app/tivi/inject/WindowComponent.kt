// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import dev.zacsweers.metro.GraphExtension

@ActivityScope
@GraphExtension
abstract class WindowComponent : ProdUiComponent {
  abstract val applicationComponent: DesktopApplicationComponent

  @GraphExtension.Factory
  fun interface Factory {
    fun create(): WindowComponent
  }

  companion object {
    fun create(applicationComponent: DesktopApplicationComponent): WindowComponent = applicationComponent.windowComponentFactory.create()
  }
}
