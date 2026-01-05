package com.kuro.android.countrytest.domain.api

import com.kuro.android.countrytest.model.District
import com.kuro.android.countrytest.model.Ward

interface LocationApi {

    suspend fun getDistrictDetail(
        countryId: Int,
        cityId: Int,
        districtId: Int
    ): District

    suspend fun getWardDetail(
        countryId: Int,
        cityId: Int,
        districtId: Int,
        wardId: Int
    ) : Ward

    suspend fun updateDistrictValue(
        countryId: Int,
        cityId: Int,
        districtId: Int,
        value: Int
    ): Boolean

    suspend fun updateWardValue(
        countryId: Int,
        cityId: Int,
        districtId: Int,
        wardId: Int,
        value: Int
    ): Boolean
}