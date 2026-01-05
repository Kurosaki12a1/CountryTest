package com.kuro.android.countrytest.ui.district

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.kuro.android.countrytest.R
import com.kuro.android.countrytest.ui.main.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DistrictControlFragment : Fragment(R.layout.fragment_district_control) {

    private val viewModel: MainViewModel by viewModels(ownerProducer = { requireParentFragment() })


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        lifecycleScope.launchWhenStarted {
            viewModel.districtValue.collect { value ->
            //    textValue.text = value?.toString() ?: "--"
            }
        }

        lifecycleScope.launchWhenStarted {
            viewModel.districtLoading.collect { loading ->
              //  progressBar.isVisible = loading
            }
        }
    }
}