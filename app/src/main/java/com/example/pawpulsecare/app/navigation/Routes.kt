package com.example.pawpulsecare.app.navigation

object Routes {
    const val LOGIN = "login"
    const val PERMISSIONS = "permissions"
    const val HOME = "home"
    const val PROFILE = "profile/{petId}"
    const val VACCINES = "vaccines/{petId}"
    const val CALENDAR = "calendar"
    const val REMINDERS = "reminders/{petId}"
    const val HEALTH = "health/{petId}"
    const val WEIGHT = "weight/{petId}"
    const val EMERGENCY = "emergency"
    const val PASSPORT = "passport/{petId}"
    const val SYNC = "sync"

    fun profile(petId: String) = "profile/$petId"
    fun vaccines(petId: String) = "vaccines/$petId"
    fun reminders(petId: String) = "reminders/$petId"
    fun health(petId: String) = "health/$petId"
    fun weight(petId: String) = "weight/$petId"
    fun passport(petId: String) = "passport/$petId"
}
