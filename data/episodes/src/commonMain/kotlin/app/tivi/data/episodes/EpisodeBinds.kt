// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.episodes

import app.tivi.data.episodes.datasource.EpisodeDataSource
import app.tivi.data.episodes.datasource.EpisodeWatchesDataSource
import app.tivi.data.episodes.datasource.SeasonsEpisodesDataSource
import app.tivi.data.episodes.datasource.TmdbEpisodeDataSourceImpl
import app.tivi.data.episodes.datasource.TmdbSeasonsEpisodesDataSourceImpl
import app.tivi.data.episodes.datasource.TraktEpisodeDataSourceImpl
import app.tivi.data.episodes.datasource.TraktEpisodeWatchesDataSource
import app.tivi.data.episodes.datasource.TraktSeasonsEpisodesDataSourceImpl
import me.tatarka.inject.annotations.Provides
import me.tatarka.inject.annotations.Qualifier

interface EpisodeBinds {

  @TraktEpisodeDataSource
  @Provides
  fun provideTraktEpisodeDataSource(
    bind: TraktEpisodeDataSourceImpl,
  ): EpisodeDataSource = bind

  @TmdbEpisodeDataSource
  @Provides
  fun provideTmdbEpisodeDataSource(
    bind: TmdbEpisodeDataSourceImpl,
  ): EpisodeDataSource = bind

  @TraktSeasonsEpisodesDataSource
  @Provides
  fun provideTraktSeasonsEpisodesDataSource(
    bind: TraktSeasonsEpisodesDataSourceImpl,
  ): SeasonsEpisodesDataSource = bind

  @TmdbSeasonsEpisodesDataSource
  @Provides
  fun provideTmdbSeasonsEpisodesDataSource(
    bind: TmdbSeasonsEpisodesDataSourceImpl,
  ): SeasonsEpisodesDataSource = bind

  @Provides
  fun provideEpisodeWatchesDataSource(
    bind: TraktEpisodeWatchesDataSource,
  ): EpisodeWatchesDataSource = bind
}

@Qualifier
annotation class TmdbEpisodeDataSource

@Qualifier
annotation class TraktEpisodeDataSource

@Qualifier
annotation class TmdbSeasonsEpisodesDataSource

@Qualifier
annotation class TraktSeasonsEpisodesDataSource
