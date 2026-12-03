package com.example.bibliodesk_movil.Modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class dataSolicitudRequest(
    @SerialName("id_libro") val idLibro: Int = 0
)
