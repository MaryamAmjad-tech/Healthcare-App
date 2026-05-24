package com.example.healthcare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HealthArticlesActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var healthArticleAdapter: HealthArticleAdapter
    private val articleList = ArrayList<HealthArticle>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_health_articles)

        db = DatabaseHelper(this)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewHealthArticles)
        recyclerView.layoutManager = LinearLayoutManager(this)

        healthArticleAdapter = HealthArticleAdapter(articleList) { article ->
            val intent = Intent(this, HealthArticleDetailsActivity::class.java)
            intent.putExtra("ARTICLE_TITLE", article.title)
            intent.putExtra("ARTICLE_CONTENT", article.content)
            intent.putExtra("ARTICLE_IMAGE_RES_ID", article.imageResId)
            startActivity(intent)
        }
        recyclerView.adapter = healthArticleAdapter

        loadHealthArticles()
    }

    private fun loadHealthArticles() {
        articleList.clear()
        articleList.addAll(db.getAllHealthArticles())
        healthArticleAdapter.notifyDataSetChanged()
    }
}
