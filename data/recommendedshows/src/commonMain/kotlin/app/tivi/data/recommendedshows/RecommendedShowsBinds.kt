// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.recommendedshows

import dev.zacsweers.metro.Provides

interface RecommendedShowsBinds {
  @Provides
  fun provideTraktRecommendedShowsDataSource(
    bind: TraktRecommendedShowsDataSource,
  ): RecommendedShowsDataSource = bind
}
