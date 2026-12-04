package com.app.berita.trpl3c.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.app.berita.trpl3c.R
import com.app.berita.trpl3c.config.ApiClient
import com.app.berita.trpl3c.models.ListArticleModel
import com.app.berita.trpl3c.pages.article.ArticleUpdateActivity
import com.squareup.picasso.Picasso

class ListArticleAdapter(
    val listArticle: List<ListArticleModel.ListArticle>
) : RecyclerView.Adapter<ListArticleAdapter.ViewArticle>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListArticleAdapter.ViewArticle {
        return ViewArticle(LayoutInflater.from(parent.context)
            .inflate(R.layout.article_layout, parent, false))
    }

    override fun onBindViewHolder(holder: ListArticleAdapter.ViewArticle, position: Int) {
        val itemArticle = listArticle[position]
        //http://10.32.51.220/api_berita_3c/asset/cover.jpg
        val urlCover = ApiClient.BASE_URL + "/api_berita_3c/asset/" + itemArticle.cover
        Picasso.get().load(urlCover)
            .into(holder.ivArticle)
        holder.tvTanggal.text = itemArticle.tgl_indo
        holder.tvJudul.text = itemArticle.judul
        holder.rbArticle.rating = itemArticle.rating_.toString().toFloat()
        holder.tvAuthor.text = itemArticle.author
        holder.btnEdit.setOnClickListener {
            holder.itemView.context.startActivity(
                Intent(holder.itemView.context,
                    ArticleUpdateActivity::class.java)
                    .putExtra("id", itemArticle.id)
                    .putExtra("user_id",itemArticle.user_id)
                    .putExtra("judul",itemArticle.judul)
                    .putExtra("isi",itemArticle.isi)
                    .putExtra("cover",itemArticle.cover)
                    .putExtra("rating",itemArticle.rating_)
            )

        }
    }

    override fun getItemCount(): Int = listArticle.size
    class ViewArticle(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val ivArticle = view.findViewById<ImageView>(R.id.ivArticle)
        val tvTanggal = view.findViewById<TextView>(R.id.tvTanggal)
        val tvJudul = view.findViewById<TextView>(R.id.tvJudul)
        val rbArticle = view.findViewById<RatingBar>(R.id.rbArticle)
        val tvAuthor = view.findViewById<TextView>(R.id.tvAuthor)
        val btnEdit = view.findViewById<ImageButton>(R.id.btnEdit)
    }
}