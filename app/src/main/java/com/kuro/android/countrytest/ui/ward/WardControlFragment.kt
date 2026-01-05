package com.kuro.android.countrytest.ui.ward

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.kuro.android.countrytest.R
import com.kuro.android.countrytest.ui.main.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class WardControlFragment : Fragment(R.layout.fragment_ward_control) {
    private val viewModel: MainViewModel by viewModels(ownerProducer = { requireParentFragment() })

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        lifecycleScope.launchWhenStarted {
            viewModel.wardValue.collect { value ->
          //      textValue.text = value?.toString() ?: "--"
            }
        }

        lifecycleScope.launchWhenStarted {
            viewModel.wardLoading.collect { loading ->
           //     progressBar.isVisible = loading
            }
        }
    }
}