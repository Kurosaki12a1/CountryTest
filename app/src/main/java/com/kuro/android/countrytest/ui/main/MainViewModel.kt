package com.kuro.android.countrytest.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kuro.android.countrytest.domain.api.LocationApi
import com.kuro.android.countrytest.model.District
import com.kuro.android.countrytest.model.Ward
import com.kuro.android.countrytest.utils.CountryStore
import com.kuro.android.countrytest.utils.commitDistrict
import com.kuro.android.countrytest.utils.commitWard
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val api : LocationApi
): ViewModel() {

    /* ================= VALUE STATE ================= */

    private val _districtValue = MutableStateFlow<Int?>(null)
    val districtValue: StateFlow<Int?> = _districtValue

    private val _wardValue = MutableStateFlow<Int?>(null)
    val wardValue: StateFlow<Int?> = _wardValue

    /* ================= LOADING STATE ================= */

    private val _districtLoading = MutableStateFlow(false)
    val districtLoading: StateFlow<Boolean> = _districtLoading

    private val _wardLoading = MutableStateFlow(false)
    val wardLoading: StateFlow<Boolean> = _wardLoading

    /* ================= CONTEXT ================= */

    private var currentDistrict: District? = null
    private var currentWard: Ward? = null

    /* =================================================
       ================= SELECT DISTRICT =================
       ================================================= */

    fun selectDistrict(district: District) {
        updateDistrictContext(district)
        fetchDistrict(district)
    }

    private fun updateDistrictContext(district: District) {
        currentDistrict = district
        _districtValue.value = district.value
    }

    private fun fetchDistrict(district: District) {
        viewModelScope.launch {
            _districtLoading.value = true

            val fresh = api.getDistrictDetail(
                district.countryId,
                district.cityId,
                district.districtId
            )

            if (!isSameDistrict(district)) {
                _districtLoading.value = false
                return@launch
            }

            applyDistrictFromServer(fresh)
        }
    }

    private fun applyDistrictFromServer(district: District) {
        currentDistrict = district
        CountryStore.selectedCountries.commitDistrict(district)

        _districtValue.value = district.value
        _districtLoading.value = false
    }

    private fun isSameDistrict(d: District): Boolean =
        currentDistrict?.let {
            it.countryId == d.countryId &&
                    it.cityId == d.cityId &&
                    it.districtId == d.districtId
        } ?: false

    /* =================================================
       ================= SELECT WARD =====================
       ================================================= */

    fun selectWard(ward: Ward) {
        updateWardContext(ward)
        fetchWard(ward)
    }

    private fun updateWardContext(ward: Ward) {
        currentWard = ward
        _wardValue.value = ward.value
    }

    private fun fetchWard(ward: Ward) {
        viewModelScope.launch {
            _wardLoading.value = true

            val fresh = api.getWardDetail(
                ward.countryId,
                ward.cityId,
                ward.districtId,
                ward.wardId
            )

            if (!isSameWard(ward)) {
                _wardLoading.value = false
                return@launch
            }

            applyWardFromServer(fresh)
        }
    }

    private fun applyWardFromServer(ward: Ward) {
        currentWard = ward
        CountryStore.selectedCountries.commitWard(ward)

        _wardValue.value = ward.value
        _wardLoading.value = false
    }

    private fun isSameWard(w: Ward): Boolean =
        currentWard?.let {
            it.countryId == w.countryId &&
                    it.cityId == w.cityId &&
                    it.districtId == w.districtId &&
                    it.wardId == w.wardId
        } ?: false
}