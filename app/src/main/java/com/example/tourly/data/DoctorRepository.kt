package com.example.tourly.data

import com.example.tourly.R
import com.example.tourly.models.Doctor

object DoctorRepository {
    val all = listOf(
        Doctor(1, "Dr. Janath Liyanage", "Dermato-Genetics", 4.0f, R.drawable.ic_person_24),
        Doctor(2, "Dr. Gayathri Diaz, M.D.", "ENT Surgeon", 4.0f, R.drawable.ic_person_24),
        Doctor(3, "Dr. Helmini Silva, Ph.D.", "Gastroenterologist", 4.5f, R.drawable.ic_person_24),
        Doctor(4, "Dr. Sophia Martinez", "Cardiology", 4.1f, R.drawable.ic_person_24)
    )
}
