package com.skillexchange.util

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.security.MessageDigest

object SecurityUtils {

    fun getEncryptedPrefs(context: Context) = EncryptedSharedPreferences.create(
        context,
        "secure_prefs",
        MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun hashPin(pin: String): String {
        val bytes = pin.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.fold("") { str, it -> str + "%02x".format(it) }
    }

    fun savePin(context: Context, pin: String) {
        val hashed = hashPin(pin)
        getEncryptedPrefs(context).edit().putString("moderator_pin", hashed).apply()
    }

    fun verifyPin(context: Context, pin: String): Boolean {
        val stored = getEncryptedPrefs(context).getString("moderator_pin", null)
        return stored == hashPin(pin)
    }
}
