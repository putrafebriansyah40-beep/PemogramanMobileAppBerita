package com.app.berita.trpl3c.config

import com.app.berita.trpl3c.models.ArticleModel
import com.app.berita.trpl3c.models.ListArticleModel
import com.app.berita.trpl3c.models.LoginModel
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface ApiService {
    //API List Article
    @GET("/api_berita_3c/article/list_article.php")
    fun getListArticle(): Call<ListArticleModel>

    @Multipart
    @POST("/api_berita_3c/article/insert_article.php")
    fun insertArticle(
        @Part("user_id") user_id: RequestBody,
        @Part("judul") judul: RequestBody,
        @Part("isi") isi: RequestBody,
        @Part cover: MultipartBody.Part,
        @Part ("rating") rating: RequestBody

    ): Call<ArticleModel>

    @Multipart
    @POST("/api_berita_3c/article/update_article.php")
    fun updateArticle(
        @Query("id") id: String,
        @Part("user_id") user_id: RequestBody,
        @Part("judul") judul: RequestBody,
        @Part("isi") isi: RequestBody,
        @Part cover: MultipartBody.Part?,
        @Part ("rating") rating: RequestBody

    ): Call<ArticleModel>

    @FormUrlEncoded
    @POST("/api_berita_3c/user/login.php")
    fun login(
        @Field("username")username: String,
        @Field("password")password: String
    ): Call<LoginModel>
}