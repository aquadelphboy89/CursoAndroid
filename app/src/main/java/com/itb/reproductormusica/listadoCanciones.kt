package com.itb.reproductormusica

class listadoCanciones {
    private val listaTotal = mutableListOf<cancion>()
    private var total = 0.0
    fun agregarCancion(song: cancion) {
        listaTotal.add(song)

    }

    fun mostrarInfo() {
        val listaOrdenada = listaTotal.sortedByDescending { it.puntuacion }

        listaOrdenada.forEach { cancion ->
            println(cancion.mostrarDetalle())
        }
    }

}