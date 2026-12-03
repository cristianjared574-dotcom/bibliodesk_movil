package com.example.bibliodesk_movil.Presentador

import com.example.bibliodesk_movil.Modelo.clsDetalleLibroModelo
import com.example.bibliodesk_movil.Vista.DetalleLibroActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class clsDetalleLibroPresentador(private val view: DetalleLibroActivity) {

    private val modelo = clsDetalleLibroModelo()

    fun cargarDetalle(idLibro: Int) {
        if (idLibro <= 0) {
            view.mostrarError("ID de libro inválido")
            return
        }

        CoroutineScope(Dispatchers.Main).launch {
            try {
                val respuesta = modelo.obtenerDetalleLibro(idLibro)

                if(respuesta.exito && respuesta.datos != null){
                    view.mostrarDetalleLibro(respuesta.datos)
                }else{
                    view.mostrarError(respuesta.mensaje)
                }
            }catch (e: Exception){
                view.mostrarError("Error:  ${e.localizedMessage ?:"Nose pudo conectar cn el servidor"}")
            }
        }
    }

    fun solicitarPrestamo(idLibro: Int){
        if(idLibro <= 0){
            view.mostrarError("libro no válido")
            return
        }
        CoroutineScope(Dispatchers.Main).launch {
            try {
                val respuesta = withContext(Dispatchers.IO){
                    modelo.solicitarPrestamo(idLibro)
                }

                if(respuesta.exito){
                    view.solicitudExitosa(respuesta.mensaje, respuesta.folioSolicitud)
                    cargarDetalle(idLibro)
                }else{
                    view.mostrarError(respuesta.mensaje)
                }
            }catch (e: Exception){
                view.mostrarError("Error al solicitar un préstamo: ${e.localizedMessage}")
            }
        }
    }
}