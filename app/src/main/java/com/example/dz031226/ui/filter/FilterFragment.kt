package com.example.dz031226.ui.filter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.dz031226.R
import com.example.dz031226.databinding.FragmentFilterBinding
import kotlinx.coroutines.launch

class FilterFragment : Fragment() {

    private var _binding: FragmentFilterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FilterViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val yearAdapter = ArrayAdapter<String>(
            requireContext(),
            android.R.layout.simple_list_item_1,
            mutableListOf()
        )
        @Suppress("UsePropertyAccessSyntax")
        binding.yearDropdown.setAdapter(yearAdapter)

        val ratingAdapter = ArrayAdapter<String>(
            requireContext(),
            android.R.layout.simple_list_item_1,
            mutableListOf()
        )
        @Suppress("UsePropertyAccessSyntax")
        binding.ratingDropdown.setAdapter(ratingAdapter)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.years.collect { years ->
                        yearAdapter.clear()
                        yearAdapter.addAll(years)
                    }
                }
                launch {
                    viewModel.selectedYear.collect { year ->
                        binding.yearDropdown.setText(year, false)
                    }
                }
                launch {
                    viewModel.ratings.collect { ratings ->
                        ratingAdapter.clear()
                        ratingAdapter.addAll(ratings)
                    }
                }
                launch {
                    viewModel.selectedRating.collect { rating ->
                        binding.ratingDropdown.setText(rating, false)
                    }
                }
            }
        }

        binding.yearDropdown.setOnItemClickListener { _, _, pos, _ ->
            yearAdapter.getItem(pos)?.let { viewModel.selectYear(it) }
        }

        binding.ratingDropdown.setOnItemClickListener { _, _, pos, _ ->
            ratingAdapter.getItem(pos)?.let { viewModel.selectRating(it) }
        }

        binding.applyButton.setOnClickListener {
            val args = Bundle().apply {
                putInt("year", viewModel.getSelectedYearInt())
                putInt("ratingFrom", viewModel.getSelectedRatingFrom())
                putInt("ratingTo", viewModel.getSelectedRatingTo())
                putString("keyword", binding.searchInput.text?.toString()?.trim() ?: "")
            }
            findNavController().navigate(R.id.action_filter_to_list, args)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}