package com.example.pawpulsecare.core.ui

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.example.pawpulsecare.R
import com.example.pawpulsecare.domain.model.PetName
import com.example.pawpulsecare.domain.model.PetType
import com.example.pawpulsecare.domain.model.VaccineStatus

@StringRes
fun VaccineStatus.labelRes(): Int = when (this) {
    VaccineStatus.PLANNED -> R.string.planned
    VaccineStatus.UPCOMING -> R.string.status_upcoming
    VaccineStatus.OVERDUE -> R.string.status_overdue
    VaccineStatus.COMPLETED -> R.string.status_completed
}

fun VaccineStatus.color(): Color = when (this) {
    VaccineStatus.PLANNED -> Color(0xFF536DFE)
    VaccineStatus.UPCOMING -> Color(0xFFFFA000)
    VaccineStatus.OVERDUE -> Color(0xFFE53935)
    VaccineStatus.COMPLETED -> Color(0xFF1FA463)
}

@StringRes
fun PetType.labelRes(): Int = when (this) {
    PetType.DOG -> R.string.species_dog
    PetType.CAT -> R.string.species_cat
    PetType.BIRD -> R.string.not_added
    PetType.OTHER -> R.string.not_added
}

@StringRes
fun PetName.labelRes(): Int = when (this) {
    PetName.MIA -> R.string.pet_mia
    PetName.KARAMEL -> R.string.pet_karamel
    PetName.LEO -> R.string.pet_leo
}
