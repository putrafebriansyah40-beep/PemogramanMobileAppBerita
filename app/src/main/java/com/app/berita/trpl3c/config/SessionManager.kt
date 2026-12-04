package com.app.berita.trpl3c.config

import android.content.Context
import androidx.core.content.edit

class SessionManager(
    val context: Context
) {
    val prefs = context.getSharedPreferences(
        "USER_LOGIN",
        Context.MODE_PRIVATE
    )
    val prefUsername = context.getSharedPreferences(
        "USERNAME",
        Context.MODE_PRIVATE
    )

    fun saveLogin(
        id: String,
        fullname: String,
        username: String,
        email: String
    ){
        prefs.edit {
            putString("id", id)
            putString("fullname", fullname)
            putString("username", username)
            putString("email", email)
        }
    }

    fun getId(): String? = prefs.getString("id",null)
    fun getFullname(): String? = prefs.getString("fullname", null)
    fun getUsername(): String? = prefs.getString("username", null)
    fun getEmail(): String? = prefs.getString("email", null)
}