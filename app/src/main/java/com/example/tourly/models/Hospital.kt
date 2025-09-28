package com.example.tourly.models

data class Hospital(val id: Int, val name: String, val location: String, val logoRes: Int, val rating: Int = 5, val likes: Int = 0)

