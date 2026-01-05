package com.kuro.android.countrytest.ui.main

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.tabs.TabLayoutMediator
import com.kuro.android.countrytest.R
import com.kuro.android.countrytest.databinding.FragmentMainBinding
import com.kuro.android.countrytest.ui.LocationPagerAdapter
import com.kuro.android.countrytest.utils.CountryStore
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainFragment : Fragment(R.layout.fragment_main) {

    private val viewModel: MainViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentMainBinding.bind(view)
        binding.vm = viewModel
        binding.lifecycleOwner = viewLifecycleOwner

        binding.viewPager.adapter = LocationPagerAdapter(this)

        TabLayoutMediator(
            binding.tabLayout,
            binding.viewPager
        ) { tab, position ->
            tab.text = if (position == 0) "District" else "Ward"
        }.attach()
    }

    private fun setupCountrySpinner(binding: FragmentMainBinding) {
        val countryIds = CountryStore.selectedCountries.map { it.countryId }

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            countryIds
        )
        binding.spinnerCountry.adapter = adapter

        binding.spinnerCountry.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    // TEST: auto select first district / ward của country
                    val country = CountryStore.selectedCountries[position]
                    val city = country.cities.first()
                    val district = city.districts.first()
                    val ward = district.wards.first()

                    viewModel.selectDistrict(district)
                    viewModel.selectWard(ward)
                }

                override fun onNothingSelected(parent: AdapterView<*>) = Unit
            }
    }
}