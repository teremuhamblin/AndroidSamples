package com.androidsamples.sources.enterprise

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import android.os.UserManager

class PolicyManager(context: Context) {

    private val appContext = context.applicationContext
    private val dpm = AppDeviceAdminReceiver.getDpm(appContext)
    private val admin: ComponentName = AppDeviceAdminReceiver.getComponentName(appContext)

    val isDeviceOwner: Boolean
        get() = dpm.isDeviceOwnerApp(appContext.packageName)

    val isProfileOwner: Boolean
        get() = dpm.isProfileOwnerApp(appContext.packageName)

    val isManaged: Boolean
        get() = isDeviceOwner || isProfileOwner

    fun addRestriction(restriction: String) {
        if (isManaged) dpm.addUserRestriction(admin, restriction)
    }

    fun clearRestriction(restriction: String) {
        if (isManaged) dpm.clearUserRestriction(admin, restriction)
    }

    fun setCameraDisabled(disabled: Boolean) {
        if (isManaged) dpm.setCameraDisabled(admin, disabled)
    }

    fun blockUninstall(packageName: String, blocked: Boolean) {
        if (isManaged) dpm.setUninstallBlocked(admin, packageName, blocked)
    }

    fun setApplicationHidden(packageName: String, hidden: Boolean): Boolean =
        isManaged && dpm.setApplicationHidden(admin, packageName, hidden)

    fun lockNow() {
        if (isManaged) dpm.lockNow()
    }

    /** Réservé au Device Owner. */
    fun disableFactoryReset(disabled: Boolean) {
        if (!isDeviceOwner) return
        if (disabled) addRestriction(UserManager.DISALLOW_FACTORY_RESET)
        else clearRestriction(UserManager.DISALLOW_FACTORY_RESET)
    }

    /** Réservé au Device Owner. */
    fun setLockTaskPackages(packages: Array<String>) {
        if (isDeviceOwner) dpm.setLockTaskPackages(admin, packages)
    }

    fun setPermissionPolicy(policy: Int = DevicePolicyManager.PERMISSION_POLICY_AUTO_GRANT) {
        if (isManaged && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            dpm.setPermissionPolicy(admin, policy)
        }
    }
}
