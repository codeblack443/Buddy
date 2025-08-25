package com.martin.devglossaryapp.model

import kotlinx.serialization.Serializable

@Serializable
data class Identity(
    val keyword: String,
    val definition: String,
    val language: String
)


