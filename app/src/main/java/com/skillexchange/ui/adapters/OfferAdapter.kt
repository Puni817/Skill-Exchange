package com.skillexchange.ui.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.skillexchange.data.model.SwapOffer
import com.skillexchange.databinding.ItemOfferBinding

class OfferAdapter(
    private val onAcceptClick: (SwapOffer) -> Unit,
    private val onMarkDoneClick: (SwapOffer) -> Unit,
    private val onChatClick: (SwapOffer) -> Unit,
    private val onCancelClick: (SwapOffer) -> Unit
) : RecyclerView.Adapter<OfferAdapter.OfferViewHolder>() {

    private var offers: List<SwapOffer> = emptyList()

    fun submitList(newOffers: List<SwapOffer>) {
        offers = newOffers
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OfferViewHolder {
        val binding = ItemOfferBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OfferViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OfferViewHolder, position: Int) {
        holder.bind(offers[position])
    }

    override fun getItemCount(): Int = offers.size

    inner class OfferViewHolder(private val binding: ItemOfferBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(offer: SwapOffer) {
            binding.statusBadge.text = offer.status
            binding.statusBadge.setBackgroundColor(
                when (offer.status) {
                    "ACCEPTED" -> Color.parseColor("#3498DB")
                    "COMPLETED" -> Color.parseColor("#27AE60")
                    "CANCELLED" -> Color.parseColor("#7F8C8D")
                    else -> Color.parseColor("#95A5A6")
                }
            )
            binding.offerSummary.text = "Swap: ${offer.skillOffered} for Post #${offer.needPostId}"
            binding.offerMessage.text = offer.message

            // Visibility logic
            val isCompleted = offer.status == "COMPLETED"
            val isCancelled = offer.status == "CANCELLED"
            val isAccepted = offer.status == "ACCEPTED"
            val isPending = offer.status == "PENDING"

            binding.btnAccept.visibility = if (isPending) View.VISIBLE else View.GONE
            binding.btnMarkDone.visibility = if (isAccepted) View.VISIBLE else View.GONE
            binding.btnCancel.visibility = if (isPending || isAccepted) View.VISIBLE else View.GONE
            binding.btnChat.visibility = if (!isCancelled) View.VISIBLE else View.GONE
            binding.completedLabel.visibility = if (isCompleted) View.VISIBLE else View.GONE

            binding.btnAccept.setOnClickListener { onAcceptClick(offer) }
            binding.btnMarkDone.setOnClickListener { onMarkDoneClick(offer) }
            binding.btnChat.setOnClickListener { onChatClick(offer) }
            binding.btnCancel.setOnClickListener { onCancelClick(offer) }
        }
    }
}
