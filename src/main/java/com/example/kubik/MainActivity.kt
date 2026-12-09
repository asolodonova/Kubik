package com.example.kubik

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.kubik.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Берем игры из общего репозитория
        val games = GameRepository.allGames

        // Заполняем карточки
        val inflater = LayoutInflater.from(this)
        for (game in games) {
            val card = inflater.inflate(R.layout.item_game_card, binding.gamesContainer, false)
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
            binding.gamesContainer.addView(card)
        }

        // Кнопка "Случайная игра"
        binding.randomButton.setOnClickListener {
            val randomGame = games.random()
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("GAME_NAME", randomGame.name)
            intent.putExtra("GAME_PLAYERS", randomGame.players)
            intent.putExtra("GAME_RULES", randomGame.rules)
            startActivity(intent)
        }

        // Кнопка "Бросить кубик"
        binding.diceButton.setOnClickListener {
            startActivity(Intent(this, DiceActivity::class.java))
        }

        // --- ПОИСК ПО ИГРАМ ---
        binding.searchInput.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                val query = s.toString().lowercase()
                val filteredGames = games.filter { it.name.lowercase().contains(query) }

                // Очищаем экран и заново заполняем отфильтрованными играми
                binding.gamesContainer.removeAllViews()
                val inflater = LayoutInflater.from(this@MainActivity)
                for (game in filteredGames) {
                    val card = inflater.inflate(R.layout.item_game_card, binding.gamesContainer, false)
                    card.findViewById<TextView>(R.id.cardTitle).text = game.name
                    card.findViewById<TextView>(R.id.cardSubtitle).text = game.players
                    card.findViewById<ImageView>(R.id.cardIcon).setImageResource(game.icon)

                    card.setOnClickListener {
                        val intent = Intent(this@MainActivity, DetailActivity::class.java)
                        intent.putExtra("GAME_NAME", game.name)
                        intent.putExtra("GAME_PLAYERS", game.players)
                        intent.putExtra("GAME_RULES", game.rules)
                        startActivity(intent)
                    }
                    binding.gamesContainer.addView(card)
                }
            }
        })

        // Нижняя навигация
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_collection -> {
                    startActivity(Intent(this, FavoritesActivity::class.java))
                    true
                }
                R.id.nav_author -> {
                    startActivity(Intent(this, AuthorActivity::class.java))
                    true
                }
                else -> true
            }
        }
        // --- ПЕРЕКЛЮЧЕНИЕ ТЕМЫ ---
        binding.themeButton.setOnClickListener {
            val currentMode = AppCompatDelegate.getDefaultNightMode()
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO) // Светлая
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES) // Темная
            }
            recreate() // Перезапускаем экран, чтобы применить тему
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}