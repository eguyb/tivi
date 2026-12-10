// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import dev.zacsweers.metro.DependencyGraph
import me.tatarka.inject.annotations.Component

@Component
@ApplicationScope
abstract class DesktopApplicationComponent :
  SharedApplicationComponent,
  ProdApplicationComponent {
  @DependencyGraph.Factory
  fun interface Factory {
    fun create(): DesktopApplicationComponent
  }

  abstract val windowComponentFactory: WindowComponent.Factory

  companion object
}
