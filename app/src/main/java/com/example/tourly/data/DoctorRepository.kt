package com.example.tourly.data
import com.example.tourly.R
import com.example.tourly.models.Doctor

object DoctorRepository {
    val all = listOf(
        Doctor(1, "Dr. Janath Liyanage", "Dermato-Genetics", R.drawable.ic_person_24, 5),
        Doctor(2, "Dr. Gayathri diaz , M.D.", "ENT Surgeon", R.drawable.ic_person_24, 4),
        Doctor(3, "Dr. helmini silva, Ph.D.", "A gastroenterologist", R.drawable.ic_person_24, 4)
    )
}