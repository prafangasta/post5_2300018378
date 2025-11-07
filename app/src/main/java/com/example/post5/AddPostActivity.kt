package com.example.post5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddPostActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        val inputTitle = findViewById<EditText>(R.id.inputTitle)
        val inputDesc = findViewById<EditText>(R.id.inputDesc)
        val inputImage = findViewById<EditText>(R.id.inputImageUrl)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val editIndex = intent.getIntExtra("editIndex", -1)
        inputTitle.setText(intent.getStringExtra("title") ?: "")
        inputDesc.setText(intent.getStringExtra("desc") ?: "")
        intent.getIntExtra("imageRes", 0).takeIf { it != 0 }?.let {
            // Dapatkan nama resource drawable jika ada
            val resName = resources.getResourceEntryName(it)
            inputImage.setText(resName)
        }

        btnSave.setOnClickListener {
            val title = inputTitle.text.toString().trim()
            val desc = inputDesc.text.toString().trim()
            val imageName = inputImage.text.toString().trim()

            if (title.isEmpty() || desc.isEmpty() || imageName.isEmpty()) {
                Toast.makeText(this, "Semua harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔹 Konversi nama string jadi resource drawable (misal "post1" → R.drawable.post1)
            val imageRes = resources.getIdentifier(imageName, "drawable", packageName)
            if (imageRes == 0) {
                Toast.makeText(this, "Gambar '$imageName' tidak ditemukan di drawable!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val post = Post(title, desc, imageRes)
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("newPost", post)
            intent.putExtra("editIndex", editIndex)
            startActivity(intent)
            finish()
        }
    }
}
