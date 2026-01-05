package com.kuro.android.countrytest.domain.impl

import android.util.Log
import com.kuro.android.countrytest.domain.api.LocationApi
import com.kuro.android.countrytest.model.District
import com.kuro.android.countrytest.model.Ward
import kotlinx.coroutines.delay
import kotlin.random.Random

class LocationApiImpl : LocationApi {

    companion object {
        private const val TAG = "LocationAPI"
    }

    private val random = Random(System.currentTimeMillis())
    override suspend fun getDistrictDetail(
        countryId: Int,
        cityId: Int,
        districtId: Int
    ): District {
        return District(0,0,0,0,listOf())
    }

    override suspend fun getWardDetail(
        countryId: Int,
        cityId: Int,
        districtId: Int,
        wardId: Int
    ): Ward {
        return Ward(0,0,0,0,0)
    }

    override suspend fun updateDistrictValue(
        countryId: Int,
        cityId: Int,
        districtId: Int,
        value: Int
    ): Boolean {
        delayRandom()
        Log.i(TAG, "District updated value=$value")
        return true
    }

    override suspend fun updateWardValue(
        countryId: Int,
        cityId: Int,
        districtId: Int,
        wardId: Int,
        value: Int
    ): Boolean {
        delayRandom()
        Log.i(TAG, "Ward updated value=$value")
        return true
    }

    private suspend fun delayRandom() {
        delay(random.nextLong(50, 800))
    }
}