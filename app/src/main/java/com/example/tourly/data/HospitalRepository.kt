package com.example.tourly.data

import com.example.tourly.R
import com.example.tourly.models.Hospital

object HospitalRepository {
    val all = listOf(
        Hospital(1, "Asiri hospital", "Galle", R.drawable.asiri, 5, 5),
        Hospital(2, "International Medical Center", "Unawatuna", R.drawable.ic_local_hospital_24, 4, 2),
        Hospital(3, "Lanka Hospitals Medical Center", "Galle", R.drawable.ic_local_hospital_24, 5, 3)
    )
}

