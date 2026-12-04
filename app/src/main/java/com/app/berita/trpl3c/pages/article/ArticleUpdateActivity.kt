package com.app.berita.trpl3c.pages.article

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.berita.trpl3c.R
import com.app.berita.trpl3c.config.ApiClient
import com.app.berita.trpl3c.databinding.ActivityArticleUpdateBinding
import com.app.berita.trpl3c.models.ArticleModel
import com.github.dhaval2404.imagepicker.ImagePicker
import com.squareup.picasso.Picasso
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class ArticleUpdateActivity : AppCompatActivity() {
    private lateinit var binding: ActivityArticleUpdateBinding
    private var imageFile: File? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityArticleUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onStart() {
        super.onStart()
        getArticle()
        getCover()
        editArticle()
    }

    private fun editArticle() {
        binding.btnSimpan.setOnClickListener {
            val id = intent.getStringExtra("id")
            val user_id = intent.getStringExtra("user_id")
            val userIdPart = user_id.toString().toRequestBody("text/plain".toMediaTypeOrNull())

            val judulPart = binding.etJudul.text.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            val isiPart = binding.etIsi.text.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            val coverPart: MultipartBody.Part? = imageFile?.let{
                MultipartBody.Part.createFormData(
                    "cover",
                    it.name,
                    it.asRequestBody("image/*".toMediaTypeOrNull())

                )
            }
            val ratingPart = binding.rbArticle.toString().toRequestBody("text/plain".toMediaTypeOrNull())
            ApiClient.apiService.updateArticle(
                id.toString(),
                userIdPart,
                judulPart,
                isiPart,
                coverPart,
                ratingPart
            ).enqueue(object : Callback<ArticleModel?> {
                override fun onResponse(
                    call: Call<ArticleModel?>,
                    response: Response<ArticleModel?>
                ) {
                    if (response.isSuccessful) {
                        val responseBody = response.body()!!
                        val status = responseBody.status
                        val message = responseBody.message
                        if (status) {
                            binding.pbArticle.visibility = View.GONE
                            startActivity(
                                Intent(
                                    this@ArticleUpdateActivity,
                                    ArticleListActivity::class.java
                                )
                            )
                        }

                        Toast.makeText(
                            this@ArticleUpdateActivity,
                            message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(call: Call<ArticleModel?>, t: Throwable) {
                    binding.pbArticle.visibility = View.GONE
                    Toast.makeText(
                        this@ArticleUpdateActivity,
                        "Koneksi Gagal: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })

        }

    }

    private fun getArticle() {
        val judul = intent.getStringExtra("judul")
        val isi = intent.getStringExtra("isi")
        val cover = intent.getStringExtra("cover")
        val rating = intent.getFloatExtra("rating", 0f)
        binding.etJudul.setText(judul)
        binding.etIsi.setText(isi)
        val urlCover = ApiClient.BASE_URL + "/api_berita_3c/asset/" + cover
        Picasso.get().load(urlCover)
            .into(binding.ivCover)
        binding.rbArticle.rating = rating
    }

    private fun getCover() {
        binding.imgBtnArticle.setOnClickListener {
            ImagePicker.with(this)
                .crop()
                .compress(512)
                .maxResultSize(512,512)
                .start()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if(resultCode == RESULT_OK && data !=null){
            val uri = data.data!!
            if(uri.scheme == "file"){
                imageFile = File(uri.path!!)
                binding.ivCover.setImageURI(uri)
                binding.ivCover.visibility = View.VISIBLE
            }
        }
    }
}