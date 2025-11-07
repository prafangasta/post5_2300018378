package com.example.post5

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var storyAdapter: StoryAdapter
    private lateinit var postAdapter: PostAdapter
    private val posts = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val storyRecycler = findViewById<RecyclerView>(R.id.storyRecycler)
        val postRecycler = findViewById<RecyclerView>(R.id.postRecycler)
        val fab = findViewById<FloatingActionButton>(R.id.fabAdd)

        // Daftar story (6 orang - urut laki, perempuan, laki, perempuan, laki, perempuan)
        val storyList = listOf(
            Story("Leo", R.drawable.story1),
            Story("Putri", R.drawable.story2),
            Story("Max", R.drawable.story3),
            Story("Marry", R.drawable.story4),
            Story("Marcel", R.drawable.story5),
            Story("Darla", R.drawable.story6)
        )

        storyAdapter = StoryAdapter(storyList)
        storyRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        storyRecycler.adapter = storyAdapter

        // Data awal post (3 foto makanan)
        posts.addAll(
            listOf(
                Post(
                    "Leo",
                    "Camilan sore favorit dengan rasa gurih dan renyah.",
                    R.drawable.post1
                ),
                Post(
                    "Max",
                    "Pasta, ayam, rice bowl, gorengan, jus, dan kopi — kombo sempurna.",
                    R.drawable.post2
                ),
                Post(
                    "Marcel",
                    "Minuman segar dan kopi hangat, teman santai sore hari.",
                    R.drawable.post3
                )
            )
        )

        // Cek jumlah story dan post di Logcat
        Log.d("MainActivity", "Story count: ${storyList.size}, Post count: ${posts.size}")

        // Adapter post
        postAdapter = PostAdapter(
            posts,
            onEdit = { position ->
                val post = posts[position]
                val intent = Intent(this, AddPostActivity::class.java)
                intent.putExtra("editIndex", position)
                intent.putExtra("title", post.title)
                intent.putExtra("desc", post.desc)
                intent.putExtra("imageRes", post.imageRes)
                startActivity(intent)
            },
            onDelete = { position ->
                AlertDialog.Builder(this)
                    .setTitle("Hapus Post")
                    .setMessage("Yakin ingin menghapus post ini?")
                    .setPositiveButton("Ya") { _, _ ->
                        posts.removeAt(position)
                        postAdapter.notifyItemRemoved(position)
                        Toast.makeText(this, "Post dihapus", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        )

        postRecycler.layoutManager = LinearLayoutManager(this)
        postRecycler.adapter = postAdapter

        fab.setOnClickListener {
            startActivity(Intent(this, AddPostActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        val newPost = intent.getSerializableExtra("newPost") as? Post
        val editIndex = intent.getIntExtra("editIndex", -1)
        if (newPost != null) {
            if (editIndex >= 0) {
                posts[editIndex] = newPost
                postAdapter.notifyItemChanged(editIndex)
                Toast.makeText(this, "Post diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                posts.add(newPost)
                postAdapter.notifyItemInserted(posts.size - 1)
                Toast.makeText(this, "Post ditambahkan", Toast.LENGTH_SHORT).show()
            }
            intent.removeExtra("newPost")
        }
    }
}
