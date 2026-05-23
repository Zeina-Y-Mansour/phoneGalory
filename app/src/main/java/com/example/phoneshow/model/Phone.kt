package com.example.phoneshow.model

data class Phone(
    val id: Int,
    val name: String,
    val brand: String,
    val price: Double,
    val imageUrl: String,
    val specs: PhoneSpecs
)

data class PhoneSpecs(
    val display: String,
    val processor: String,
    val ram: String,
    val storage: String,
    val camera: String,
    val battery: String,
    val os: String
)