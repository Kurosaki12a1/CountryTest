package com.kuro.android.countrytest.utils

import com.kuro.android.countrytest.model.City
import com.kuro.android.countrytest.model.Country
import com.kuro.android.countrytest.model.District
import com.kuro.android.countrytest.model.Ward

object CountryStore {
    var selectedCountries: MutableList<Country> = fakeCountries.toMutableList()

}


val fakeCountries: List<Country> = listOf(

    Country(
        countryId = 1,
        cities = listOf(
            City(
                cityId = 1,
                countryId = 1,
                districts = listOf(
                    District(
                        districtId = 1,
                        cityId = 1,
                        countryId = 1,
                        value = 10,
                        wards = listOf(
                            Ward(
                                wardId = 1,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 101
                            ),
                            Ward(
                                wardId = 2,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 102
                            ),
                            Ward(
                                wardId = 3,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 102
                            ),
                            Ward(
                                wardId = 4,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 102
                            ),
                            Ward(
                                wardId = 5,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 102
                            ),
                            Ward(
                                wardId = 6,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 102
                            ),
                            Ward(
                                wardId = 7,
                                districtId = 1,
                                cityId = 1,
                                countryId = 1,
                                value = 102
                            ),
                            Ward(wardId = 8, districtId = 1, cityId = 1, countryId = 1, value = 102)
                        )
                    ),
                    District(
                        districtId = 2,
                        cityId = 1,
                        countryId = 1,
                        value = 20,
                        wards = listOf(
                            Ward(
                                wardId = 1,
                                districtId = 2,
                                cityId = 1,
                                countryId = 1,
                                value = 201
                            ),
                            Ward(wardId = 2, districtId = 2, cityId = 1, countryId = 1, value = 202)
                        )
                    )
                )
            )
        )
    ),

    Country(
        countryId = 2,
        cities = listOf(
            City(
                cityId = 1,
                countryId = 2,
                districts = listOf(
                    District(
                        districtId = 1,
                        cityId = 1,
                        countryId = 2,
                        value = 30,
                        wards = listOf(
                            Ward(
                                wardId = 1,
                                districtId = 1,
                                cityId = 1,
                                countryId = 2,
                                value = 301
                            ),
                            Ward(wardId = 2, districtId = 1, cityId = 1, countryId = 2, value = 302)
                        )
                    )
                )
            )
        )
    )
)