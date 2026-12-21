package com.androidsamples.sources.enterprise

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.Context
import android.content.Intent

object ProvisioningHelper {

    const val REQUEST_PROVISION_PO = 1001

    /** Lance le provisioning d'un Profile Owner (profil professionnel). */
    fun startProfileOwnerProvisioning(activity: Activity) {
        val intent = Intent(DevicePolicyManager.ACTION_PROVISION_MANAGED_PROFILE).apply {
            putExtra(
                DevicePolicyManager.EXTRA_PROVISIONING_DEVICE_ADMIN_COMPONENT_NAME,
                AppDeviceAdminReceiver.getComponentName(activity)
            )
        }
        if (intent.resolveActivity(activity.packageManager) != null) {
            activity.startActivityForResult(intent, REQUEST_PROVISION_PO)
        }
    }

    fun isProvisioned(context: Context): Boolean =
        PolicyManager(context).isManaged

    /** Commande ADB pour activer le Device Owner (appareil sans compte). */
    fun deviceOwnerAdbCommand(context: Context): String =
        "adb shell dpm set-device-owner " +
            AppDeviceAdminReceiver.getComponentName(context).flattenToShortString()
}
