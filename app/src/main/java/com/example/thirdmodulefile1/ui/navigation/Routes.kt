package com.example.thirdmodulefile1.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data class Details(val itemTitle: String)

@Serializable
data object Counter
