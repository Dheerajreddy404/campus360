package com.example.campus360.data

import com.example.campus360.model.Location

class LocationRepository {
    fun getAllLocations(): List<Location> = LocationsData.locations

    fun getLocationById(id: String): Location? =
        LocationsData.locations.firstOrNull { it.id == id }
}