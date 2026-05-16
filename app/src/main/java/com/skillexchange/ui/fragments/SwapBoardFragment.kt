package com.skillexchange.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.chip.Chip
import com.skillexchange.R
import com.skillexchange.databinding.FragmentSwapBoardBinding
import com.skillexchange.ui.SwapBoardViewModel
import com.skillexchange.ui.adapters.PostAdapter

class SwapBoardFragment : Fragment() {

    private var _binding: FragmentSwapBoardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SwapBoardViewModel by viewModels()
    private lateinit var adapter: PostAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSwapBoardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = PostAdapter { post ->
            // In a real app, this would open an offer dialog
            // For now, let's just navigate to offers to show it works
            findNavController().navigate(R.id.swapOfferFragment)
        }
        binding.postsRecyclerView.adapter = adapter

        viewModel.posts.observe(viewLifecycleOwner) { posts ->
            adapter.submitList(posts)
        }

        binding.skillChipGroup.setOnCheckedChangeListener { group, checkedId ->
            val chip = group.findViewById<Chip>(checkedId)
            val skill = chip?.text?.toString() ?: ""
            viewModel.setFilter(skill)
        }

        binding.fabPostNeed.setOnClickListener {
            findNavController().navigate(R.id.action_swapBoardFragment_to_postNeedFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
