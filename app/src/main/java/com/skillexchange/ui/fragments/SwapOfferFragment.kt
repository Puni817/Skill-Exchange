package com.skillexchange.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.skillexchange.R
import com.skillexchange.databinding.FragmentSwapOfferBinding
import com.skillexchange.ui.SwapOfferViewModel
import com.skillexchange.ui.adapters.OfferAdapter

class SwapOfferFragment : Fragment() {

    private var _binding: FragmentSwapOfferBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SwapOfferViewModel by viewModels()
    private lateinit var adapter: OfferAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSwapOfferBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = OfferAdapter(
            onAcceptClick = { viewModel.acceptOffer(it) },
            onMarkDoneClick = { viewModel.completeSwap(it) },
            onChatClick = { 
                findNavController().navigate(
                    R.id.action_swapOfferFragment_to_negotiationFragment,
                    bundleOf("offerId" to it.id)
                )
            },
            onCancelClick = { viewModel.cancelOffer(it) }
        )
        binding.offersRecyclerView.adapter = adapter

        viewModel.myOffers.observe(viewLifecycleOwner) { offers ->
            adapter.submitList(offers)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
