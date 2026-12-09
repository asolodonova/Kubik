package com.example.kubik

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.kubik.databinding.ActivityAuthorBinding

class AuthorActivity : AppCompatActivity() {

    private var _binding: ActivityAuthorBinding? = null
    private val binding get() = _binding!!

    // Обработчик выбора фото из галереи
    private val pickImage = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val imageUri: Uri? = result.data?.data
            imageUri?.let {
                // Сохраняем картинку в интерфейсе
                binding.avatarImage.setImageURI(it)
                // Сохраняем картинку в память телефона
                FavoritesManager.saveAvatar(this, it.toString())
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAuthorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Загружаем ранее сохраненное фото (если есть)
        val savedAvatar = FavoritesManager.getAvatar(this)
        if (savedAvatar != null) {
            binding.avatarImage.setImageURI(Uri.parse(savedAvatar))
        }

        binding.backButton.setOnClickListener { finish() }
        binding.backBottomButton.setOnClickListener { finish() }

        // Кнопка смены фото
        binding.changePhotoButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImage.launch(intent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}