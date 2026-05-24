package com.example.healthcare

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HealthArticleAdapter(
    private val articleList: List<HealthArticle>,
    private val onItemClick: (HealthArticle) -> Unit
) : RecyclerView.Adapter<HealthArticleAdapter.HealthArticleViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HealthArticleViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_health_article, parent, false)
        return HealthArticleViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: HealthArticleViewHolder, position: Int) {
        val currentItem = articleList[position]
        holder.titleTextView.text = currentItem.title
        holder.articleImageView.setImageResource(currentItem.imageResId)
        holder.itemView.setOnClickListener { onItemClick(currentItem) }
    }

    override fun getItemCount() = articleList.size

    class HealthArticleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTextView: TextView = itemView.findViewById(R.id.textViewArticleTitle)
        val articleImageView: ImageView = itemView.findViewById(R.id.imageViewArticle)
    }
}
