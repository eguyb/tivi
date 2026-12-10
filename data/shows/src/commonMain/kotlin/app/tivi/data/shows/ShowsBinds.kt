// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.shows

import app.tivi.inject.ApplicationScope
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.Qualifier

interface ShowsBinds {
  @TraktShowDataSource
  @ApplicationScope
  @Provides
  fun bindTraktShowDataSource(bind: TraktShowDataSourceImpl): ShowDataSource = bind

  @TmdbShowDataSource
  @ApplicationScope
  @Provides
  fun bindTmdbShowDataSource(bind: TmdbShowDataSourceImpl): ShowDataSource = bind
}

@Qualifier
annotation class TmdbShowDataSource

@Qualifier
annotation class TraktShowDataSource
