package com.skillexchange.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.chip.Chip
import com.skillexchange.databinding.FragmentProfileBinding
import com.skillexchange.ui.ProfileViewModel
import com.skillexchange.ui.adapters.LedgerAdapter
import com.skillexchange.util.getTrustBadge

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ProfileViewModel by viewModels()
    private lateinit var ledgerAdapter: LedgerAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ledgerAdapter = LedgerAdapter()
        binding.ledgerRecyclerView.adapter = ledgerAdapter

        viewModel.profile.observe(viewLifecycleOwner) { profile ->
            profile?.let {
                binding.profileName.text = it.name
                binding.avatarCircle.text = it.name.take(1)
                binding.nameEditText.setText(it.name)
                binding.bioEditText.setText(it.bio)
                
                // Display trust badge
                binding.trustBadge.text = getTrustBadge(it.trustScore)
                
                // Setup chips for current skills
                binding.mySkillsChipGroup.removeAllViews()
                it.skills.split(",").forEach { skill ->
                    val chip = Chip(requireContext())
                    chip.text = skill
                    chip.isCheckable = true
                    chip.isChecked = true
                    binding.mySkillsChipGroup.addView(chip)
                }
            }
        }

        viewModel.balance.observe(viewLifecycleOwner) { balance ->
            binding.skillPointBalance.text = "$balance SP"
        }

        viewModel.ledger.observe(viewLifecycleOwner) { ledger ->
            ledgerAdapter.submitList(ledger)
        }

        binding.btnSaveProfile.setOnClickListener {
            val name = binding.nameEditText.text.toString()
            val bio = binding.bioEditText.text.toString()
            val currentProfile = viewModel.profile.value ?: return@setOnClickListener
            
            val updatedProfile = currentProfile.copy(name = name, bio = bio)
            viewModel.saveProfile(updatedProfile)
            Toast.makeText(context, "Profile Saved!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
