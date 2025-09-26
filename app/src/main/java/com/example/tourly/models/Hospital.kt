package com.example.tourly.models

data class Hospital(
    val id: Int,
    val name: String,
    val location: String,
    val rating: Int,
    val likes: Int,
    val logoRes: Int
)
