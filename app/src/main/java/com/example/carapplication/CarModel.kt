package com.example.carapplication

import java.io.Serializable

data class CarModel(
    val Image: String,
    val title: String,
    val desc: String,
    val stat: String
): Serializable
