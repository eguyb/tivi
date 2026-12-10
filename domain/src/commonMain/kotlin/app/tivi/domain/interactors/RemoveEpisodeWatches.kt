// Copyright 2019, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.domain.interactors

import app.tivi.data.episodes.SeasonsEpisodesRepository
import app.tivi.domain.Interactor
import app.tivi.util.AppCoroutineDispatchers
import dev.zacsweers.metro.Inject
import kotlinx.coroutines.withContext

@Inject
class RemoveEpisodeWatches(
  private val seasonsEpisodesRepository: Lazy<SeasonsEpisodesRepository>,
  private val dispatchers: AppCoroutineDispatchers,
) : Interactor<RemoveEpisodeWatches.Params, Unit>() {
  override suspend fun doWork(params: Params) {
    withContext(dispatchers.io) {
      seasonsEpisodesRepository.value.removeAllEpisodeWatches(params.episodeId)
    }
  }

  data class Params(val episodeId: Long)
}
