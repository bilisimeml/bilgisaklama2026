package com.example.bilgisaklama2026

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bilgisaklama2026.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var kaydedilecekIsim = ""

    private lateinit var kayitliBilgi: SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // name parametresi paket adı alır
        kayitliBilgi = getSharedPreferences("com.example.bilgisaklama2026", MODE_PRIVATE)

        binding.txtSonuc.text = getString(
            R.string.kayitli_kullanici,
            kayitliBilgi.getString("kullanici", "")
        )

    }

    fun kaydet(view: View) {
        kaydedilecekIsim = binding.etKullaniciGiris.text.toString()

        if (kaydedilecekIsim.isEmpty()) {
            Toast.makeText(this, "Boş bırakmayınız", Toast.LENGTH_LONG).show()
            return
        }

        kayitliBilgi.edit().putString("kullanici", kaydedilecekIsim).apply()

        binding.txtSonuc.text = getString(R.string.kayitli_kullanici, kaydedilecekIsim)

    }

    fun sil(view: View) {
        val silinecekIsim = kayitliBilgi.getString("kullanici", "")

        if (silinecekIsim != ""){
            kayitliBilgi.edit().remove("kullanici").apply()
            binding.txtSonuc.text = getString(R.string.kayitli_kullanici, "")
        }else{
            Toast.makeText(this, "Silinecek kayıt yok", Toast.LENGTH_LONG).show()
        }
    }
}