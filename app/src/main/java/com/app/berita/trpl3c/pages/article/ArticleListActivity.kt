package com.app.berita.trpl3c.pages.article

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.berita.trpl3c.R
import com.app.berita.trpl3c.adapters.ListArticleAdapter
import com.app.berita.trpl3c.config.ApiClient
import com.app.berita.trpl3c.databinding.ActivityArticleListBinding
import com.app.berita.trpl3c.models.ListArticleModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ArticleListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityArticleListBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityArticleListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onStart() {
        super.onStart()
        showListArticle()
        binding.favArticle.setOnClickListener {
            startActivity(Intent(
                this,
                ArticleTambahActivity::class.java
            ))
        }
    }

    private fun showListArticle() {
        binding.pbArticle.visibility = android.view.View.VISIBLE
        ApiClient.apiService.getListArticle().enqueue(object : Callback<ListArticleModel>{
            override fun onResponse(
                call: Call<ListArticleModel?>,
                response: Response<ListArticleModel?>
            ) {
                if(response.isSuccessful){
                    val response_body = response.body()!!
                    val status = response_body.status
                    val message = response_body.message
                    val listArticle = response_body.listArticle
                    binding.rvArticle.adapter =
                        ListArticleAdapter(listArticle)
                }
                binding.pbArticle.visibility = View.GONE

            }

            override fun onFailure(
                call: Call<ListArticleModel?>,
                t: Throwable
            ) {
                binding.linearWarning.visibility = View.VISIBLE
            }
        })
    }
}