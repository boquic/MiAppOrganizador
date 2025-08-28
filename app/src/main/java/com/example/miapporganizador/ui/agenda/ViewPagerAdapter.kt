package com.example.miapporganizador.ui.agenda

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.miapporganizador.ui.agenda.CompletadasFragment
import com.example.miapporganizador.ui.agenda.EnProgresoFragment
import com.example.miapporganizador.ui.agenda.PendientesFragment

class ViewPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3 // Tenemos 3 pestañas

    override fun createFragment(position: Int): Fragment {
        // Retorna el fragmento correspondiente a la posición de la pestaña
        return when (position) {
            0 -> PendientesFragment()
            1 -> EnProgresoFragment()
            2 -> CompletadasFragment()
            else -> throw IllegalStateException("Posición no válida")
        }
    }
}