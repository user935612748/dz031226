package com.example.dz031226.ui.welcome

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.OvershootInterpolator
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.dz031226.R
import com.example.dz031226.databinding.FragmentWelcomeBinding

class WelcomeFragment : Fragment() {

    private var _binding: FragmentWelcomeBinding? = null
    private val binding get() = _binding!!

    private var logoRotationAnimator: ObjectAnimator? = null
    private var logoAlphaAnimator: ObjectAnimator? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWelcomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.welcomeSubtitleText.translationY = 40f
        binding.startButton.scaleX = 0.7f
        binding.startButton.scaleY = 0.7f

        startObjectAnimator()
        startViewPropertyAnimation()

        binding.startButton.setOnClickListener {
            findNavController().navigate(R.id.action_welcome_to_filter)
        }
    }

    private fun startObjectAnimator() {
        logoRotationAnimator = ObjectAnimator
            .ofFloat(binding.logoImage, View.ROTATION, 0f, 360f)
            .apply {
                duration = 900
                interpolator = OvershootInterpolator()
                start()
            }

        logoAlphaAnimator = ObjectAnimator
            .ofFloat(binding.logoImage, View.ALPHA, 0f, 1f)
            .apply {
                duration = 600
                start()
            }
    }

    private fun startViewPropertyAnimation() {
        binding.welcomeSubtitleText.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(300)
            .setDuration(600)
            .start()

        binding.startButton.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setStartDelay(600)
            .setDuration(500)
            .start()
    }

    override fun onDestroyView() {
        logoRotationAnimator?.cancel()
        logoAlphaAnimator?.cancel()
        logoRotationAnimator = null
        logoAlphaAnimator = null
        super.onDestroyView()
        _binding = null
    }
}