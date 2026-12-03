package com.example.bibliodesk_movil.Modelo

import com.example.bibliodesk_movil.Red.RetrofitCliente

class clsLoginModelo {
    /*suspend fun iniciarSesion(Matricula: String, clave: String): dataLoginResponse{
        val request = dataLoginRequest(matricula = Matricula, password = clave)
        return RetrofitCliente.apiService.iniciarSesion(request)
    }*/
    suspend fun iniciarSesion(matricula: String, clave: String): dataLoginResponse {
        val request = dataLoginRequest(matricula = matricula, password = clave)

        sesionUsuario.cerrarSesion()

        val respuesta = RetrofitCliente.apiService.iniciarSesion(request)

        val datos = respuesta.body() ?: throw Exception("No se pudo iniciar sesión")

        if (datos.exito) {
            sesionUsuario.cookie = respuesta.headers()
                .values("Set-Cookie")
                .lastOrNull { it.startsWith("PHPSESSID=") }
                ?.substringBefore(";")
                ?: throw Exception("No se recibió la sesión")
        }

        return datos
    }
}