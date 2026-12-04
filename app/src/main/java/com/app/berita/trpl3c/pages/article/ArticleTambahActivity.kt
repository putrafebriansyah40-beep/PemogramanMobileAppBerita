package com.app.berita.trpl3c.pages.article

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
import com.app.berita.trpl3c.databinding.ActivityArticleTambahBinding
import com.app.berita.trpl3c.models.ArticleModel
import com.github.dhaval2404.imagepicker.ImagePicker
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File

class ArticleTambahActivity : AppCompatActivity() {
    private lateinit var binding: ActivityArticleTambahBinding
    private var imageFile: File? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityArticleTambahBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onStart() {
        super.onStart()
        getCover()
        tambahArticle()
    }

    private fun tambahArticle() {
        binding.btnSimpan.setOnClickListener {
            val user_id = "1"
            val judul = binding.etJudul.text.toString()
            val  isi = binding.etIsi.text.toString()
            val rating = binding.rbArticle.rating.toString()

            if((judul.isNotEmpty())
                && (isi.isNotEmpty())
                && (rating.isNotEmpty())
                && (imageFile!=null)
                ){

                val userIdPart =
                    user_id.toRequestBody("text/plain".toMediaTypeOrNull())
                val judulPart =
                    judul.toRequestBody(("text/plain".toMediaTypeOrNull()))
                val isiPart =
                    isi.toRequestBody("text/plain".toMediaTypeOrNull())
                val coverPart = MultipartBody.Part.createFormData(
                    "cover",
                    imageFile!!.name,
                    imageFile!!.asRequestBody(
                        "image/*".toMediaType())
                )
                val ratingPart = rating.toRequestBody("text/plain".toMediaTypeOrNull())
                binding.pbArticle.visibility = View.VISIBLE
                binding.btnSimpan.visibility = View.GONE
                ApiClient.apiService.insertArticle(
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
                       if (response.isSuccessful){
                           val responseBody = response.body()!!
                           val status = responseBody.status
                           val message = responseBody.message
                           if(status){
                               binding.pbArticle.visibility = View.GONE
                               startActivity(Intent(
                                   this@ArticleTambahActivity,
                                   ArticleListActivity::class.java
                               ))
                           }

                           Toast.makeText(this@ArticleTambahActivity,
                               message,
                               Toast.LENGTH_LONG).show()
                       }
                    }

                    override fun onFailure(call: Call<ArticleModel?>, t: Throwable) {
                        binding.pbArticle.visibility = View.GONE
                        binding.btnSimpan.visibility = View.VISIBLE
                        Toast.makeText(
                            this@ArticleTambahActivity,
                            "Koneksi Gagal: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })

            }else{
                Toast.makeText(this,
                    "Lengkapi Semua Input",
                    Toast.LENGTH_LONG).show()
            }
        }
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