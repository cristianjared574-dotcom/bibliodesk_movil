package com.example.bibliodesk_movil.Modelo

import com.example.bibliodesk_movil.Red.RetrofitCliente

class clsDetalleLibroModelo {
    suspend fun obtenerDetalleLibro(idLibro: Int): dataLibroDetalleResponse {
        return RetrofitCliente.apiService.obtenerDetalleLibro(idLibro)
    }

    suspend fun solicitarPrestamo(idLibro: Int): dataSolicitudResponse{
        val cookie = sesionUsuario.cookie?: throw Exception("Debes iniciar sesion")
        val request = dataSolicitudRequest(idLibro = idLibro)
        return RetrofitCliente.apiService.solicitarPrestamo(cookie, request)
    }
}