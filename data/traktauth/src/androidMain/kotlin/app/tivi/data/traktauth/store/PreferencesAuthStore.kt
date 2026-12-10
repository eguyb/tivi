// Copyright 2022, Google LLC, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.data.traktauth.store

import android.content.SharedPreferences
import androidx.core.content.edit
import app.tivi.data.traktauth.AppAuthAuthStateWrapper
import app.tivi.data.traktauth.AuthState
import me.tatarka.inject.annotations.Inject
import me.tatarka.inject.annotations.Qualifier

@Qualifier
annotation class AuthSharedPreferences

@Inject
class PreferencesAuthStore(
  @AuthSharedPreferences private val authPrefs: Lazy<SharedPreferences>,
) : AuthStore {
  override suspend fun get(): AuthState? {
    return authPrefs.value
      .getString(KEY, null)
      ?.let(::AppAuthAuthStateWrapper)
  }

  override suspend fun save(state: AuthState) {
    authPrefs.value.edit(commit = true) {
      putString(KEY, state.serializeToJson())
    }
  }

  override suspend fun clear() {
    authPrefs.value.edit(commit = true) {
      remove(KEY)
    }
  }

  private companion object {
    private const val KEY = "stateJson"
  }
}
