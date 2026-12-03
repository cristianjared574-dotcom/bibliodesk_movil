package com.example.bibliodesk_movil.Modelo

object sesionUsuario {
    var cookie: String? = null

    fun cerrarSesion(){
        cookie = null
    }
}