// Copyright 2024, Christopher Banes and the Tivi project contributors
// SPDX-License-Identifier: Apache-2.0

package app.tivi.core.permissions

import dev.zacsweers.metro.Provides

// moko-permissions 0.18.1's iOS klib fails to link under Kotlin 2.5 ("IrSimpleFunctionSymbolImpl is
// already bound"), so iOS uses a no-op controller, as desktop does. Notification opt-in won't
// prompt for permission on iOS until moko-permissions is upgraded.
actual interface PermissionsPlatformComponent {
  @Provides
  fun providePermissionController(): PermissionsController = EmptyPermissionController
}

internal object EmptyPermissionController : PermissionsController {
  override suspend fun providePermission(permission: Permission) = getPermissionState(permission)

  override suspend fun isPermissionGranted(permission: Permission): Boolean = false

  override suspend fun getPermissionState(permission: Permission): PermissionState =
    PermissionState.NotDetermined

  override fun openAppSettings() = Unit
}
