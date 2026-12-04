package com.app.berita.trpl3c.pages.user

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.berita.trpl3c.MainActivity
import com.app.berita.trpl3c.R
import com.app.berita.trpl3c.config.ApiClient
import com.app.berita.trpl3c.config.ApiService
import com.app.berita.trpl3c.config.SessionManager
import com.app.berita.trpl3c.databinding.ActivityLoginBinding
import com.app.berita.trpl3c.models.LoginModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onStart() {
        super.onStart()
        loginUser()
    }

    private fun loginUser() {
        binding.btnLogin.setOnClickListener {
            binding.pbLogin.visibility = View.VISIBLE
            binding.btnLogin.visibility = View.GONE
            val username =  binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()
            ApiClient.apiService.login(
                username,
                password
            ).enqueue(object : Callback<LoginModel>{
                override fun onResponse(
                    call: Call<LoginModel?>,
                    response: Response<LoginModel?>
                ) {
                    if(response.isSuccessful){
                        val response_body = response.body()!!
                        if(response_body.status){
                            //berhasil login
                            val sessionManager = SessionManager(this@LoginActivity)
                            sessionManager.saveLogin(
                                response_body.user.id,
                                response_body.user.fullname,
                                response_body.user.username,
                                response_body.user.email
                            )
                            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        }else{
                            Toast.makeText(this@LoginActivity,
                                response_body.message,
                                Toast.LENGTH_LONG).show()
                        }
                    }
                    binding.pbLogin.visibility = View.GONE
                    binding.btnLogin.visibility = View.VISIBLE
                }

                override fun onFailure(
                    call: Call<LoginModel?>,
                    t: Throwable
                ) {
                    binding.pbLogin.visibility = View.GONE
                    binding.btnLogin.visibility = View.VISIBLE
                    Toast.makeText(this@LoginActivity,
                        "Gagal Terhubung ke API",
                        Toast.LENGTH_LONG).show()
                }
            })
        }
    }
}