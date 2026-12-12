package com.example.dz031226.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import coil.load
import com.example.dz031226.R
import com.example.dz031226.databinding.FragmentDetailBinding
import kotlinx.coroutines.launch

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.details.collect { d ->
                        if (d == null) {
                            binding.contentScrollView.visibility = View.GONE
                            return@collect
                        }
                        binding.contentScrollView.visibility = View.VISIBLE
                        binding.titleText.text = d.displayName
                        binding.yearText.text = d.year?.toString() ?: "—"
                        binding.ratingText.text = d.ratingKinopoisk?.toString() ?: "—"
                        binding.genresText.text = d.genresText
                        binding.countriesText.text = d.countriesText
                        binding.descriptionText.text = d.description ?: "Описание отсутствует"
                        binding.posterImage.load(d.posterUrl) {
                            crossfade(true)
                            placeholder(R.drawable.ic_placeholder)
                            error(R.drawable.ic_placeholder)
                        }
                    }
                }

                launch {
                    viewModel.isLoading.collect { isLoading ->
                        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                    }
                }

                launch {
                    viewModel.error.collect { err ->
                        if (err != null) {
                            binding.errorText.visibility = View.VISIBLE
                            binding.errorText.text = err
                            binding.contentScrollView.visibility = View.GONE
                        } else {
                            binding.errorText.visibility = View.GONE
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}