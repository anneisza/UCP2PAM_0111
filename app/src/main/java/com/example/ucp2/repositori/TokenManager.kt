package com.example.ucp2.repositori

import android.content.Context

class TokenManager(context: Context) {
    private val prefs = context.getSharedPreferences("ternakku_prefs", Context.MODE_PRIVATE)

    fun simpanToken(token: String, username: String?) {
        prefs.edit()
            .putString(KEY_TOKEN, token)
            .putString(KEY_USERNAME, username)
            .apply()
    }

    fun ambilToken(): String? = prefs.getString(KEY_TOKEN, null)

    fun ambilUsername(): String? = prefs.getString(KEY_USERNAME, null)

    fun hapusToken() {
        prefs.edit().clear().apply()
    }

    fun sudahLogin(): Boolean = !ambilToken().isNullOrBlank()

    private companion object {
        const val KEY_TOKEN = "token"
        const val KEY_USERNAME = "username"
    }
}