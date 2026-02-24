package com.example.voltadriver

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel

class LicenseViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("license_prefs", Context.MODE_PRIVATE)

    var licenseInfo = mutableStateOf(LicenseInfo())
        private set

    init {
        loadData()
    }

    fun updateLicenseNumber(number: String) {
        licenseInfo.value = licenseInfo.value.copy(licenseNumber = number)
        saveData()
    }

    fun updateDateOfBirth(dob: Long) {
        licenseInfo.value = licenseInfo.value.copy(dateOfBirth = dob)
        saveData()
    }

    fun updateFrontImage(uri: Uri?) {
        licenseInfo.value = licenseInfo.value.copy(frontImageUri = uri)
        saveData()
    }

    fun updateBackImage(uri: Uri?) {
        licenseInfo.value = licenseInfo.value.copy(backImageUri = uri)
        saveData()
    }

    private fun saveData() {
        prefs.edit().apply {
            putString("dl_number", licenseInfo.value.licenseNumber)
            putLong("dob", licenseInfo.value.dateOfBirth ?: 0L)
            putString("front_image", licenseInfo.value.frontImageUri?.toString())
            putString("back_image", licenseInfo.value.backImageUri?.toString())
            apply()
        }
    }

    fun loadData() {
        val dlNumber = prefs.getString("dl_number", "") ?: ""
        val dob = prefs.getLong("dob", 0L)
        val frontImage = prefs.getString("front_image", null)
        val backImage = prefs.getString("back_image", null)

        licenseInfo.value = LicenseInfo(
            licenseNumber = dlNumber,
            dateOfBirth = if (dob == 0L) null else dob,
            frontImageUri = frontImage?.let { Uri.parse(it) },
            backImageUri = backImage?.let { Uri.parse(it) }
        )
    }


    fun resetLicense() {
        licenseInfo.value = LicenseInfo()
        prefs.edit().clear().apply()
    }
}