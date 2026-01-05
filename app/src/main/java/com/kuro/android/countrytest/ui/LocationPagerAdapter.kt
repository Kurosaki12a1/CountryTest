package com.kuro.android.countrytest.ui

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.kuro.android.countrytest.ui.district.DistrictControlFragment
import com.kuro.android.countrytest.ui.ward.WardControlFragment

class LocationPagerAdapter(
    fragment: Fragment
) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment =
        when (position) {
            0 -> DistrictControlFragment()
            else -> WardControlFragment()
        }
}