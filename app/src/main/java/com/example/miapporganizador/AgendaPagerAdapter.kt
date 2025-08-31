package com.example.miapporganizador

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class AgendaPagerAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {
    private val fragments = listOf(
        PendientesFragment(),
        EnProgresoFragment(),
        CompletadasFragment()
    )

    override fun getItemCount(): Int = fragments.size
    override fun createFragment(position: Int): Fragment = fragments[position]
}