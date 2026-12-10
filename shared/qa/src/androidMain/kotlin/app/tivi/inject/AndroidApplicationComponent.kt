// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import android.app.Application
import com.chuckerteam.chucker.api.ChuckerInterceptor
import dev.zacsweers.metro.DependencyGraph
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.IntoSet
import me.tatarka.inject.annotations.Provides
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor

@Component
@ApplicationScope
abstract class AndroidApplicationComponent :
  SharedApplicationComponent,
  QaApplicationComponent {
  abstract val androidActivityComponentFactory: AndroidActivityComponent.Factory

  abstract val application: Application

  @DependencyGraph.Factory
  fun interface Factory {
    fun create(@dev.zacsweers.metro.Provides application: Application): AndroidApplicationComponent
  }

  @ApplicationScope
  @IntoSet
  @Provides
  fun provideHttpLoggingInterceptor(): Interceptor = HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BASIC
  }

  @ApplicationScope
  @IntoSet
  @Provides
  fun provideChuckerInterceptor(
    context: Application,
  ): Interceptor = ChuckerInterceptor.Builder(context).build()

  companion object
}
