package com.example.healthcare

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HealthArticleDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_article_details)

        val titleTextView = findViewById<TextView>(R.id.textViewArticleTitle)
        val contentTextView = findViewById<TextView>(R.id.textViewArticleContent)
        val articleImageView = findViewById<ImageView>(R.id.imageViewArticle)

        val title = intent.getStringExtra("ARTICLE_TITLE") ?: ""
        val content = intent.getStringExtra("ARTICLE_CONTENT") ?: ""
        val imageResId = intent.getIntExtra("ARTICLE_IMAGE_RES_ID", 0)

        titleTextView.text = title
        contentTextView.text = content
        if (imageResId != 0) {
            articleImageView.setImageResource(imageResId)
        }
    }
}
