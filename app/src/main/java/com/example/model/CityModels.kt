package com.example.model

data class CategoryItem(
    val id: String,
    val title: String,
    val iconResName: String,
    val categoryType: CategoryType,
    val row: Int
)

enum class CategoryType {
    DOCTOR, HOSPITAL, DIAGNOSTIC, PHARMACY,
    BLOOD_BANK, AMBULANCE, FIRE_SERVICE, POLICE,
    BUS_SCHEDULE, TRAIN_SCHEDULE, RENT_A_CAR, COURIER,
    TOURIST_SPOT, EDUCATION, TUITION, LAWYER,
    BUY_SELL, TO_LET, HOTEL, HISTORY
}

data class ServiceEntry(
    val id: String,
    val categoryType: CategoryType,
    val title: String,
    val subtitle: String,
    val address: String,
    val phone: String,
    val details: String,
    val timing: String = ""
)

data class NoticeItem(
    val id: String,
    val text: String,
    val date: String
)

data class BannerItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val imageUrl: String
)
