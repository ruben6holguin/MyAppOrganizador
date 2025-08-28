package com.example.myapporganizador

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class AgendaPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> PendientesFragment()
            1 -> EnProgresoFragment()
            2 -> CompletadasFragment()
            else -> throw IllegalArgumentException("Invalid position")
        }
    }
}