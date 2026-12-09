package com.example.kubik

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.kubik.databinding.ActivityFavoritesBinding

class FavoritesActivity : AppCompatActivity() {

    private var _binding: ActivityFavoritesBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backButton.setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        loadFavorites()
    }

    private fun loadFavorites() {
        val favorites = FavoritesManager.getFavorites(this)
        binding.favoritesContainer.removeAllViews()

        if (favorites.isEmpty()) {
            binding.emptyText.isVisible = true
        } else {
            binding.emptyText.isVisible = false
            val inflater = LayoutInflater.from(this)

            for (gameName in favorites) {
                // Берем игру из общего репозитория!
                val game = GameRepository.allGames.find { it.name == gameName } ?: continue

                val card = inflater.inflate(R.layout.item_game_card, binding.favoritesContainer, false)
                card.findViewById<TextView>(R.id.cardTitle).text = game.name
                card.findViewById<TextView>(R.id.cardSubtitle).text = game.players
                card.findViewById<ImageView>(R.id.cardIcon).setImageResource(game.icon)

                card.setOnClickListener {
                    val intent = Intent(this, DetailActivity::class.java)
                    intent.putExtra("GAME_NAME", game.name)
                    intent.putExtra("GAME_PLAYERS", game.players)
                    intent.putExtra("GAME_RULES", game.rules)
                    startActivity(intent)
                }
                binding.favoritesContainer.addView(card)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}