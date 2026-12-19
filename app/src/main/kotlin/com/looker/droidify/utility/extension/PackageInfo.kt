package com.looker.droidify.utility.extension

import android.content.pm.PackageInfo
import android.content.pm.Signature
import com.looker.droidify.model.InstalledItem
import com.looker.droidify.utility.common.extension.calculateHash
import com.looker.droidify.utility.common.extension.singleSignature
import com.looker.droidify.utility.common.extension.versionCodeCompat

/**
 * @param apkSignature the signature of the installed APK file, for a package whose
 * [PackageInfo] carries a spoofed signature. Releases are signed with the real one.
 */
fun PackageInfo.toInstalledItem(apkSignature: Signature? = null): InstalledItem {
    val signatureString = (apkSignature ?: singleSignature)?.calculateHash().orEmpty()
    return InstalledItem(
        packageName,
        versionName.orEmpty(),
        versionCodeCompat,
        signatureString,
    )
}
