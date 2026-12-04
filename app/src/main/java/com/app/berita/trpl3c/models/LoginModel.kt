package com.app.berita.trpl3c.models

data class LoginModel(
    val status: Boolean,
    val message: String,
    val user: User
){
    data class User(
        val id: String,
        val fullname: String,
        val username: String,
        val email: String
    )
}
