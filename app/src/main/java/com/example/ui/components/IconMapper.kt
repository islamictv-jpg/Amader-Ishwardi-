package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

object IconMapper {
    fun getIcon(iconName: String): ImageVector {
        return when (iconName) {
            "ic_medical_services" -> Icons.Default.MedicalServices
            "ic_local_hospital" -> Icons.Default.LocalHospital
            "ic_biotech" -> Icons.Default.Biotech
            "ic_local_pharmacy" -> Icons.Default.LocalPharmacy
            "ic_bloodtype" -> Icons.Default.Bloodtype
            "ic_emergency" -> Icons.Default.Emergency
            "ic_local_fire_department" -> Icons.Default.LocalFireDepartment
            "ic_local_police" -> Icons.Default.LocalPolice
            "ic_directions_bus" -> Icons.Default.DirectionsBus
            "ic_train" -> Icons.Default.Train
            "ic_car_rental" -> Icons.Default.CarRental
            "ic_local_shipping" -> Icons.Default.LocalShipping
            "ic_landscape" -> Icons.Default.Landscape
            "ic_school" -> Icons.Default.School
            "ic_menu_book" -> Icons.Default.MenuBook
            "ic_gavel" -> Icons.Default.Gavel
            "ic_storefront" -> Icons.Default.Storefront
            "ic_home" -> Icons.Default.Home
            "ic_restaurant" -> Icons.Default.Restaurant
            "ic_history_edu" -> Icons.Default.HistoryEdu
            else -> Icons.Default.Category
        }
    }
}
