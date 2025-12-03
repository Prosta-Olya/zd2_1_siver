package com.example.zd2_siver

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.*
import org.json.JSONObject
import java.net.URL

class MoviesScreen : AppCompatActivity() {

    private val apiKey = "16c4916c"
    private val movieIds = listOf("tt3896198", "tt0944947", "tt0898266")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies_screen)

        lifecycleScope.launch {
            loadMultiplePosters()
        }
    }

    private suspend fun loadMultiplePosters() {
        val container = findViewById<LinearLayout>(R.id.postersContainer)

        for (imdbId in movieIds) {
            try {
                val posterUrl = fetchPosterUrl(imdbId)
                if (posterUrl != null && posterUrl != "N/A") {
                    withContext(Dispatchers.Main) {
                        val imageView = ImageView(this@MoviesScreen).apply {
                            scaleType = ImageView.ScaleType.FIT_CENTER
                            layoutParams = LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                400
                            ).apply {
                                setMargins(0, 16, 0, 16)
                            }
                        }
                        Glide.with(this@MoviesScreen)
                            .load(posterUrl)
                            .into(imageView)
                        container.addView(imageView)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MoviesScreen, "Ошибка загрузки фильма $imdbId", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private suspend fun fetchPosterUrl(imdbId: String): String? = withContext(Dispatchers.IO) {
        try {
            val url = "https://www.omdbapi.com/?i=$imdbId&apikey=$apiKey"
            val response = URL(url).readText()
            val json = JSONObject(response)
            if (json.getString("Response") == "True") {
                json.optString("Poster", null)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}