package com.skillexchange.ui.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.skillexchange.data.model.NeedPost
import com.skillexchange.databinding.ItemPostBinding
import com.skillexchange.util.getTrustBadge

class PostAdapter(private val onOfferClick: (NeedPost) -> Unit) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private var posts: List<NeedPost> = emptyList()

    fun submitList(newPosts: List<NeedPost>) {
        posts = newPosts
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(posts[position])
    }

    override fun getItemCount(): Int = posts.size

    inner class PostViewHolder(private val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(post: NeedPost) {
            binding.skillChip.text = post.skillRequired
            binding.urgencyBadge.text = post.urgency
            binding.urgencyBadge.setBackgroundColor(
                when (post.urgency) {
                    "Today" -> Color.parseColor("#E74C3C")
                    "This Week" -> Color.parseColor("#F39C12")
                    else -> Color.parseColor("#2ECC71")
                }
            )
            binding.taskDescription.text = post.description
            binding.authorInfo.text = "By ${post.authorName} (${getTrustBadge(0)})" // In real app, fetch trust score
            binding.durationInfo.text = "${post.durationHours} hrs"
            
            binding.btnMakeOffer.setOnClickListener { onOfferClick(post) }
        }
    }
}
