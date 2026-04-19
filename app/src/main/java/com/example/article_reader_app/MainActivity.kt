package com.example.newsreaderapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.NestedScrollView

class MainActivity : AppCompatActivity() {

    private var isBookmarked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val scrollView = findViewById<NestedScrollView>(R.id.scrollView)

        val intro = findViewById<TextView>(R.id.sectionIntro)
        val key = findViewById<TextView>(R.id.sectionKey)
        val analysis = findViewById<TextView>(R.id.sectionAnalysis)
        val conclusion = findViewById<TextView>(R.id.sectionConclusion)

        findViewById<Button>(R.id.btnIntro).setOnClickListener {
            scrollView.smoothScrollTo(0, intro.top)
        }

        findViewById<Button>(R.id.btnKey).setOnClickListener {
            scrollView.smoothScrollTo(0, key.top)
        }

        findViewById<Button>(R.id.btnAnalysis).setOnClickListener {
            scrollView.smoothScrollTo(0, analysis.top)
        }

        findViewById<Button>(R.id.btnConclusion).setOnClickListener {
            scrollView.smoothScrollTo(0, conclusion.top)
        }

        findViewById<Button>(R.id.btnTop).setOnClickListener {
            scrollView.smoothScrollTo(0, 0)
        }

        val bookmark = findViewById<ImageButton>(R.id.btnBookmark)
        bookmark.setOnClickListener {
            isBookmarked = !isBookmarked

            if (isBookmarked) {
                bookmark.setImageResource(android.R.drawable.btn_star_big_on)
                Toast.makeText(this, "Article Bookmarked", Toast.LENGTH_SHORT).show()
            } else {
                bookmark.setImageResource(android.R.drawable.btn_star_big_off)
                Toast.makeText(this, "Bookmark Removed", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<ImageButton>(R.id.btnShare).setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "AI is Transforming the Future")
            startActivity(Intent.createChooser(intent, "Share via"))
        }
    }
}
