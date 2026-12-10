// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.relatedshows

import app.tivi.inject.ApplicationScope
import me.tatarka.inject.annotations.Provides
import me.tatarka.inject.annotations.Qualifier

interface RelatedShowsBinds {
  @TmdbRelatedShowsDataSource
  @ApplicationScope
  @Provides
  fun provideTmdbRelatedShowsDataSource(
    bind: TmdbRelatedShowsDataSourceImpl,
  ): RelatedShowsDataSource = bind

  @TraktRelatedShowsDataSource
  @ApplicationScope
  @Provides
  fun provideTraktRelatedShowsDataSource(
    bind: TraktRelatedShowsDataSourceImpl,
  ): RelatedShowsDataSource = bind
}

@Qualifier
annotation class TmdbRelatedShowsDataSource

@Qualifier
annotation class TraktRelatedShowsDataSource
