// Copyright 2023, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import android.app.Activity
import dev.zacsweers.metro.GraphExtension
import me.tatarka.inject.annotations.Provides

@ActivityScope
@GraphExtension
abstract class AndroidActivityComponent :
  SharedActivityComponent,
  ProdUiComponent {
  @GraphExtension.Factory
  fun interface Factory {
    fun create(@dev.zacsweers.metro.Provides activity: Activity): AndroidActivityComponent
  }

  companion object {
    fun create(activity: Activity, applicationComponent: AndroidApplicationComponent): AndroidActivityComponent = applicationComponent.androidActivityComponentFactory.create(activity)
  }
}
