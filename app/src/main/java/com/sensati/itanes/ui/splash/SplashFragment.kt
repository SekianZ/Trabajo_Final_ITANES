package com.sensati.itanes.ui.splash

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.res.ResourcesCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.sensati.itanes.R

class SplashFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val titleTextView = view.findViewById<TextView>(R.id.splash_title)
        val subtitleTextView = view.findViewById<TextView>(R.id.splash_subtitle)

        try {
            // Para título (Bold)
            val workSansBold = ResourcesCompat.getFont(requireContext(), R.font.work_sans_bold)
            titleTextView?.typeface = workSansBold

            // Para subtítulo (Medium)
            val workSansMedium = ResourcesCompat.getFont(requireContext(), R.font.work_sans_medium)
            subtitleTextView?.typeface = workSansMedium

        } catch (e: Exception) {
            e.printStackTrace()
        }

        Handler(Looper.getMainLooper()).postDelayed({
            findNavController().navigate(R.id.action_splash_to_login)
        }, 3000)
    }
}