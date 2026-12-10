// Copyright 2018, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.inject

import dev.zacsweers.metro.Qualifier
import dev.zacsweers.metro.Scope

@Scope
annotation class ApplicationScope

@Scope
annotation class ActivityScope

@Qualifier
annotation class ApplicationCoroutineScope
