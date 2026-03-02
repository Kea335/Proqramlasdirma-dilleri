package com.example.seminar

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.seminar.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityDetailBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)



            val titleTxt = findViewById<TextView>(R.id.detailTitle)
            val descTxt = findViewById<TextView>(R.id.detailDesc)
            val imageImg = findViewById<ImageView>(R.id.detailImage)

            // Gelen verileri alıyoruz
            val ad = intent.getStringExtra("AD")
            val aciklama = intent.getStringExtra("ACIKLAMA")
            val resim = intent.getIntExtra("RESIM", 0)

            // Ekrana yerleştiriyoruz
            titleTxt.text = ad
            descTxt.text = aciklama
            imageImg.setImageResource(resim)
        }

    }
