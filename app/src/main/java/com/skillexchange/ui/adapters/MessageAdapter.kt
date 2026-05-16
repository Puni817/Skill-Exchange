package com.skillexchange.ui.adapters

import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.skillexchange.R
import com.skillexchange.data.model.NegotiationMessage
import com.skillexchange.databinding.ItemMessageBinding
import java.text.SimpleDateFormat
import java.util.*

class MessageAdapter : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    private var messages: List<NegotiationMessage> = emptyList()

    fun submitList(newMessages: List<NegotiationMessage>) {
        messages = newMessages
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val binding = ItemMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MessageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(messages[position])
    }

    override fun getItemCount(): Int = messages.size

    inner class MessageViewHolder(private val binding: ItemMessageBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(message: NegotiationMessage) {
            val isMe = message.senderId == 1
            
            val params = binding.messageContainer.layoutParams as LinearLayout.LayoutParams
            if (isMe) {
                params.gravity = Gravity.END
                binding.messageText.setBackgroundResource(R.drawable.message_bubble_sent)
                binding.senderName.gravity = Gravity.END
                binding.timestamp.gravity = Gravity.END
            } else {
                params.gravity = Gravity.START
                binding.messageText.setBackgroundResource(R.drawable.message_bubble_received)
                binding.senderName.gravity = Gravity.START
                binding.timestamp.gravity = Gravity.START
            }
            binding.messageContainer.layoutParams = params

            binding.senderName.text = message.senderName
            binding.messageText.text = message.text
            binding.timestamp.text = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(message.timestamp))
        }
    }
}
