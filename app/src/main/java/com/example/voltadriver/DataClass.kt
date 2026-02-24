package com.example.voltadriver

import android.net.Uri

data class LicenseInfo(
    val licenseNumber: String = "",
    val dateOfBirth: Long? = null,
    val frontImageUri: Uri? = null,
    val backImageUri: Uri? = null
)

