package com.skillexchange.ui.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.skillexchange.data.model.SkillPointLedger
import com.skillexchange.databinding.ItemLedgerBinding
import java.text.SimpleDateFormat
import java.util.*

class LedgerAdapter : RecyclerView.Adapter<LedgerAdapter.LedgerViewHolder>() {

    private var entries: List<SkillPointLedger> = emptyList()

    fun submitList(newEntries: List<SkillPointLedger>) {
        entries = newEntries
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LedgerViewHolder {
        val binding = ItemLedgerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LedgerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LedgerViewHolder, position: Int) {
        holder.bind(entries[position])
    }

    override fun getItemCount(): Int = entries.size

    inner class LedgerViewHolder(private val binding: ItemLedgerBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(entry: SkillPointLedger) {
            binding.ledgerDescription.text = entry.description
            binding.ledgerDate.text = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(entry.timestamp))
            binding.ledgerAmount.text = if (entry.amount >= 0) "+${entry.amount}" else "${entry.amount}"
            binding.ledgerAmount.setTextColor(
                if (entry.amount >= 0) Color.parseColor("#2ECC71") else Color.parseColor("#E74C3C")
            )
        }
    }
}
