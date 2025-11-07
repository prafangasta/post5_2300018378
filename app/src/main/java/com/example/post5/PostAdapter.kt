package com.example.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val posts: List<Post>,
    private val onEdit: (Int) -> Unit,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val postImage: ImageView = view.findViewById(R.id.postImage)
        val postTitle: TextView = view.findViewById(R.id.postTitle)
        val postDesc: TextView = view.findViewById(R.id.postDesc)
        val menuBtn: ImageView = view.findViewById(R.id.menuBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.postTitle.text = post.title
        holder.postDesc.text = post.desc
        holder.postImage.setImageResource(post.imageRes)

        holder.menuBtn.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, holder.menuBtn)
            popup.menu.add("Edit")
            popup.menu.add("Hapus")
            popup.setOnMenuItemClickListener {
                when (it.title) {
                    "Edit" -> onEdit(position)
                    "Hapus" -> onDelete(position)
                }
                true
            }
            popup.show()
        }
    }

    override fun getItemCount() = posts.size
}
