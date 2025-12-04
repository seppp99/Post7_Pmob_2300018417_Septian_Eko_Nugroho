package com.asep.post7_417
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.google.android.material.appbar.MaterialToolbar

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDetail)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        // Ambil data
        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val pages = intent.getStringExtra("pages")
        val description = intent.getStringExtra("description")
        val coverUrl = intent.getStringExtra("cover")

        // Hubungkan view
        val ivCover = findViewById<ImageView>(R.id.ivCover)
        val tvTitle = findViewById<TextView>(R.id.txtTitleDetail)
        val tvOriginalTitle = findViewById<TextView>(R.id.txtOriginalTitleDetail)
        val tvRelease = findViewById<TextView>(R.id.txtReleaseDetail)
        val tvpages = findViewById<TextView>(R.id.txtPagesDetail)
        val tvDescription = findViewById<TextView>(R.id.txtDescriptionDetail)

        // Set text
        tvTitle.text = title
        tvOriginalTitle.text = originalTitle
        tvRelease.text = releaseDate
        tvpages.text = "Pages: $pages"
        tvDescription.text = description

        Glide.with(this)
            .load(coverUrl)
            .into(ivCover)
    }
}