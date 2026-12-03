package com.example.bibliodesk_movil.InterfaceApi

import com.example.bibliodesk_movil.Modelo.dataCatalogoLibros
import com.example.bibliodesk_movil.Modelo.dataCategorias
import com.example.bibliodesk_movil.Modelo.dataCerrarSesion
import com.example.bibliodesk_movil.Modelo.dataContenidoLibro
import com.example.bibliodesk_movil.Modelo.dataInicioResponse
import com.example.bibliodesk_movil.Modelo.dataLibroDetalle
import com.example.bibliodesk_movil.Modelo.dataLibroDetalleResponse
import com.example.bibliodesk_movil.Modelo.dataLoginRequest
import com.example.bibliodesk_movil.Modelo.dataLoginResponse
import com.example.bibliodesk_movil.Modelo.dataPerfil
import com.example.bibliodesk_movil.Modelo.dataPrestamoHistorial
import com.example.bibliodesk_movil.Modelo.dataRegistroRequest
import com.example.bibliodesk_movil.Modelo.dataRegistroResponse
import com.example.bibliodesk_movil.Modelo.dataSolicitudRequest
import com.example.bibliodesk_movil.Modelo.dataSolicitudResponse
import okhttp3.Cookie
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @GET("obtener_categorias.php")
    suspend fun obtenerCategorias(): List<dataCategorias>

    @GET("obtener_libros.php")
    suspend fun obtenerLibros(@Query("id_categoria") idCategoria: Int): List<dataCatalogoLibros>

    @GET("libro_detalle.php")
    suspend fun obtenerDetalleLibro(@Query("id_libro")idLibro: Int): dataLibroDetalleResponse

    @POST("login.php")
    suspend fun iniciarSesion(@Body request: dataLoginRequest): Response<dataLoginResponse>

    @GET("perfil_usuario.php")
    suspend fun obtenerPerfil(@Query("id_usuario")idUsuario: Int): dataPerfil

    @GET("cerrar_sesion.php")
    suspend fun cerrarSesion(): dataCerrarSesion

    @POST("registrar_usuario.php")
    suspend fun registrarUsuario(@Body request: dataRegistroRequest): dataRegistroResponse

    @GET("obtener_inicio.php")
    suspend fun obtenerInicio(@Query("id_usuario") idUsuario: Int): dataInicioResponse

    @GET("historial_prestamo.php")
    suspend fun obtenerHistorialPrestamos(@Query("id_usuario") idUsuario: Int): List<dataPrestamoHistorial>

    @GET("visor_libro.php")
    suspend fun obtenerContenidoLibro(@Query("id_libro") idLibro: Int): List<dataContenidoLibro>

    @POST("solicitar_prestamo.php")
    suspend fun solicitarPrestamo(@Header("Cookie") cookie: String, @Body request: dataSolicitudRequest): dataSolicitudResponse
}