package com.app.berita.trpl3c.models

data class ListArticleModel(
    val status: Boolean,
    val message: String,
    val listArticle: List<ListArticle>,
){
    data class ListArticle(
        val id: String,
        val user_id: String,
        val author: String,
        val judul: String,
        val isi: String,
        val cover: String,
        val tgl_indo: String,
        val rating_: Float
    )
}
