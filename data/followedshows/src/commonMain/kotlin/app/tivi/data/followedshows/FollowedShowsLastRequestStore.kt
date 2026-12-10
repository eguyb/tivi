// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.followedshows

import app.tivi.data.daos.LastRequestDao
import app.tivi.data.lastrequests.GroupLastRequestStore
import app.tivi.data.models.Request
import dev.zacsweers.metro.Inject

@Inject
class FollowedShowsLastRequestStore(
  dao: LastRequestDao,
) : GroupLastRequestStore(Request.FOLLOWED_SHOWS, dao)
