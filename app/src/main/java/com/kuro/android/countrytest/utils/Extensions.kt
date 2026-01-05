package com.kuro.android.countrytest.utils

import com.kuro.android.countrytest.model.Country
import com.kuro.android.countrytest.model.District
import com.kuro.android.countrytest.model.Ward

fun MutableList<Country>.commitDistrict(updated: District) {
    forEachIndexed { ci, country ->
        if (country.countryId != updated.countryId) return@forEachIndexed

        country.cities.forEachIndexed { cityIndex, city ->
            if (city.cityId != updated.cityId) return@forEachIndexed

            val di = city.districts.indexOfFirst {
                it.districtId == updated.districtId &&
                        it.cityId == updated.cityId &&
                        it.countryId == updated.countryId
            }

            if (di != -1) {
                val newCity = city.copy(
                    districts = city.districts.toMutableList().apply {
                        this[di] = updated
                    }
                )

                this[ci] = country.copy(
                    cities = country.cities.toMutableList().apply {
                        this[cityIndex] = newCity
                    }
                )
                return
            }
        }
    }
}

fun MutableList<Country>.commitWard(updated: Ward) {
    forEachIndexed { ci, country ->
        if (country.countryId != updated.countryId) return@forEachIndexed

        country.cities.forEachIndexed { cityIndex, city ->
            if (city.cityId != updated.cityId) return@forEachIndexed

            city.districts.forEachIndexed { di, district ->
                if (
                    district.districtId == updated.districtId &&
                    district.cityId == updated.cityId &&
                    district.countryId == updated.countryId
                ) {
                    val wi = district.wards.indexOfFirst {
                        it.wardId == updated.wardId &&
                                it.districtId == updated.districtId &&
                                it.cityId == updated.cityId &&
                                it.countryId == updated.countryId
                    }

                    if (wi != -1) {
                        val newDistrict = district.copy(
                            wards = district.wards.toMutableList().apply {
                                this[wi] = updated
                            }
                        )

                        val newCity = city.copy(
                            districts = city.districts.toMutableList().apply {
                                this[di] = newDistrict
                            }
                        )

                        this[ci] = country.copy(
                            cities = country.cities.toMutableList().apply {
                                this[cityIndex] = newCity
                            }
                        )
                        return
                    }
                }
            }
        }
    }
}