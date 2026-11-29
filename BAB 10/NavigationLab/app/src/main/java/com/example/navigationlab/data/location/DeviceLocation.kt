package com.example.navigationlab.data.location

data class DeviceLocation(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float? = null,
    val accessType: String = "Approximate",
    val timestamp: Long = System.currentTimeMillis()
)