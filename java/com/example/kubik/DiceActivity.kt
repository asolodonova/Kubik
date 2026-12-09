package com.example.kubik

import android.media.MediaPlayer
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DiceActivity : AppCompatActivity() {

    // Объявляем переменные для наших элементов
    private lateinit var diceImage: ImageView
    private lateinit var resultText: TextView
    private lateinit var rollButton: Button

    private val diceFaces = arrayOf(
        R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
        R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Подключаем разметку стандартным способом
        setContentView(R.layout.activity_dice)

        // Находим элементы на экране по их ID
        val backButton = findViewById<ImageButton>(R.id.backButton)
        diceImage = findViewById(R.id.diceImage)
        resultText = findViewById(R.id.resultText)
        rollButton = findViewById(R.id.rollButton)

        // Клик по кнопке "Назад"
        backButton.setOnClickListener { finish() }

        // Клик по кнопке "Бросить"
        rollButton.setOnClickListener { throwDice() }

        // Клик по самому кубику
        diceImage.setOnClickListener { throwDice() }
    }

    private fun throwDice() {
        // 1. Генерируем случайное число
        val randomIndex = (0..5).random()
        val resultNumber = randomIndex + 1

        // 2. Меняем картинку и текст
        diceImage.setImageResource(diceFaces[randomIndex])
        resultText.text = "Выпало: $resultNumber"

        // 3. Звук
        try {
            val mediaPlayer = MediaPlayer.create(this, R.raw.dice_sound)
            mediaPlayer.start()
            mediaPlayer.setOnCompletionListener { it.release() }
        } catch (e: Exception) {
            // Если звука нет, просто игнорируем
        }

        // 4. Анимация
        val animation = AnimationUtils.loadAnimation(this, R.anim.dice_roll)
        diceImage.startAnimation(animation)
    }
}