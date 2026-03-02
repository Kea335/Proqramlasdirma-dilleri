package com.example.seminar

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.seminar.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var Binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        Binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(Binding.root)

        // Bütün kartları tanımlıyoruz
        val cardKotlin = findViewById<View>(R.id.cardKotlin)
        val cardFlutter = findViewById<View>(R.id.cardFlutter)
        val cardPython = findViewById<View>(R.id.cardPython)
        val cardJS = findViewById<View>(R.id.cardJS)
        val cardJava = findViewById<View>(R.id.cardJava)
        val cardC = findViewById<View>(R.id.cardC)

        // Tıklama olayları ve Azerbaycan dilinde açıklamalar
        cardKotlin.setOnClickListener {
            detayaGit("Kotlin", "Kotlin, Android tətbiqlər hazırlamaq üçün rəsmi və müasir proqramlaşdırma dilidir. Google tərəfindən tövsiyə olunur.", R.drawable.kotlin)
        }

        cardFlutter.setOnClickListener {
            detayaGit("Flutter", "Flutter, tək kod bazası ilə həm Android, həm də iOS üçün yüksək performanslı tətbiqlər yaratmağa imkan verən bir framework-dür.", R.drawable.fluter)
        }

        cardPython.setOnClickListener {
            detayaGit("Python", "Python, süni intellekt, məlumat elmi və veb inkişafı üçün istifadə olunan, öyrənilməsi asan və çox populyar bir dildir.", R.drawable.pythun)
        }

        cardJS.setOnClickListener {
            detayaGit("JavaScript", "JavaScript, veb səhifələri interaktiv etmək üçün istifadə olunan, dünyanın ən geniş yayılmış proqramlaşdırma dillərindən biridir.", R.drawable.javascript)
        }

        cardJava.setOnClickListener {
            detayaGit("Java", "Java, 'bir dəfə yaz, hər yerdə işlət' prinsipi ilə tanınan, böyük korporativ sistemlərdə geniş istifadə olunan güclü dildir.", R.drawable.java)
        }

        cardC.setOnClickListener {
            detayaGit("C++", "C++, sistem proqramlaşdırması, oyun inkişafı və performansın vacib olduğu sahələrdə istifadə olunan sürətli və güclü bir dildir.", R.drawable.c)
        }
    }

        // Ortak fonksiyon (Tekrardan kurtulmak için)
        private fun detayaGit(ad: String, aciklama: String, resim: Int) {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("AD", ad)
            intent.putExtra("ACIKLAMA", aciklama)
            intent.putExtra("RESIM", resim)
            startActivity(intent)
        }
    }

