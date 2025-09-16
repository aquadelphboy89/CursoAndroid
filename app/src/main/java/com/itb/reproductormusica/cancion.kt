package com.itb.reproductormusica

class cancion (var nombre: String, var artista: String, var puntuacion: Double) {

    fun mostrarDetalle(): String {
        //println("Producto: $nombre - Precio: $precio")
        return "Nombre: $nombre - Artista: $artista - Puntuacion: $puntuacion"
    }
}