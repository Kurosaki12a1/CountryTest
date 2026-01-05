package com.kuro.android.countrytest.model

data class Country(
    val countryId: Int,
    val cities: List<City>
)

data class City(
    val cityId: Int,
    val countryId: Int,
    val districts: List<District>
)

data class District(
    val districtId: Int,
    val cityId: Int,
    val countryId: Int,
    val value: Int,
    val wards: List<Ward>
)

data class Ward(
    val wardId: Int,
    val districtId: Int,
    val cityId: Int,
    val countryId: Int,
    val value: Int
)