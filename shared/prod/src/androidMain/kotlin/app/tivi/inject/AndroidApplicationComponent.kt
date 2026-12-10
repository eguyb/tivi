// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import android.app.Application
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import okhttp3.Interceptor

@DependencyGraph
@ApplicationScope
abstract class AndroidApplicationComponent :
  SharedApplicationComponent,
  ProdApplicationComponent {
  abstract val androidActivityComponentFactory: AndroidActivityComponent.Factory

  abstract val application: Application

  @DependencyGraph.Factory
  fun interface Factory {
    fun create(@Provides application: Application): AndroidApplicationComponent
  }

  /**
   * We have no interceptors in the standard release currently
   */
  @Provides
  fun provideInterceptors(): Set<Interceptor> = emptySet()

  companion object
}
