package com.skillexchange.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.skillexchange.databinding.FragmentNegotiationBinding
import com.skillexchange.ui.NegotiationViewModel
import com.skillexchange.ui.adapters.MessageAdapter

class NegotiationFragment : Fragment() {

    private var _binding: FragmentNegotiationBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NegotiationViewModel by viewModels()
    private lateinit var adapter: MessageAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNegotiationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val offerId = arguments?.getInt("offerId") ?: -1
        viewModel.init(offerId)

        adapter = MessageAdapter()
        binding.messagesRecyclerView.adapter = adapter

        viewModel.messages.observe(viewLifecycleOwner) { messages ->
            adapter.submitList(messages)
            if (messages.isNotEmpty()) {
                binding.messagesRecyclerView.scrollToPosition(messages.size - 1)
            }
        }

        binding.btnSend.setOnClickListener {
            val text = binding.messageEditText.text.toString()
            if (text.isNotEmpty()) {
                viewModel.sendMessage(text, "Ravi Kumar")
                binding.messageEditText.setText("")
            }
        }

        // Action buttons logic (simplified for now, should ideally be linked to SwapOfferViewModel too)
        binding.btnAccept.setOnClickListener { /* Accept logic */ }
        binding.btnMarkDone.setOnClickListener { /* Mark done logic */ }
        binding.btnCancel.setOnClickListener { /* Cancel logic */ }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
