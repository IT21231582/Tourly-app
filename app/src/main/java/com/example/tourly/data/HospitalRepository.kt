package com.example.tourly.data

import com.example.tourly.R
import com.example.tourly.models.Hospital

object HospitalRepository {
    val all = listOf(
        Hospital(1, "Asiri hospital", "Galle", 5, 0, R.drawable.ic_local_hospital_24),
        Hospital(2, "International Medical Center", "Unawatuna", 4, 0, R.drawable.ic_local_hospital_24),
        Hospital(3, "Lanka Hospitals Medical Center", "Galle", 5, 0, R.drawable.ic_local_hospital_24)
    )
}
