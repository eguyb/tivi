// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.popularshows

import dev.zacsweers.metro.Provides

interface PopularShowsBinds {
  @Provides
  fun provideTraktPopularShowsDataSource(
    bind: TraktPopularShowsDataSource,
  ): PopularShowsDataSource = bind
}
