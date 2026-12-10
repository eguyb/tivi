// Copyright 2023, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.traktauth

import dev.zacsweers.metro.Inject

@Inject
class DesktopTraktLoginAction : TraktLoginAction {
  override suspend operator fun invoke(): AuthState? {
    return null
  }
}
