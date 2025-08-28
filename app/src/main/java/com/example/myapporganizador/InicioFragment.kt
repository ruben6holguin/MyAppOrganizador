package com.example.myapporganizador

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class InicioFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Puedes inflar un layout XML o crear una vista programáticamente
        val textView = TextView(requireContext())
        textView.text = "Fragmento de Inicio"
        textView.textSize = 24f
        return textView
    }
}