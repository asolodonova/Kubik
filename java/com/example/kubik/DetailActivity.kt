package com.example.kubik

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.kubik.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private var _binding: ActivityDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val gameName = intent.getStringExtra("GAME_NAME") ?: "Игра"
        val gamePlayers = intent.getStringExtra("GAME_PLAYERS") ?: "2-4 игрока"
        val gameRules = intent.getStringExtra("GAME_RULES") ?: "Правила не найдены."

        binding.detailTitle.text = gameName
        binding.playersText.text = gamePlayers
        binding.difficultyText.text = "Сложность: Средняя"
        binding.rulesText.text = gameRules

        binding.backButton.setOnClickListener { finish() }

        // Логика кнопки "Добавить в любимое"
        updateFavButton(gameName)

        binding.addButton.setOnClickListener {
            if (FavoritesManager.getFavorites(this).contains(gameName)) {
                FavoritesManager.removeFavorite(this, gameName)
            } else {
                FavoritesManager.saveFavorite(this, gameName)
            }
            updateFavButton(gameName)
        }
    }

    private fun updateFavButton(gameName: String) {
        val isFav = FavoritesManager.getFavorites(this).contains(gameName)
        if (isFav) {
            binding.addButton.text = "♥ Удалить из любимого"
            binding.addButton.setBackgroundResource(R.drawable.bg_button) // Твой родной розовый
        } else {
            binding.addButton.text = "♡ Добавить в любимое"
            binding.addButton.setBackgroundResource(R.drawable.bg_button) // Твой родной розовый
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}