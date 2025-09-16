package com.itb.reproductormusica


fun main() {
    // Declaracion variables
    val playlist = listadoCanciones()
    var continuar = true
    // Agregar productos al carrito
    while(continuar){
        println("Ingrese el nombre de la cancion: ")
        val nombre = readLine()
        println("Ingrese el nombre del artista: ")
        val artista = readLine()
        println("Ingrese la puntuacion de la cancion: ")
        val puntuacion = readLine()
        val nuevaCancion = cancion(nombre.toString(), artista.toString(), puntuacion!!.toDouble())
        playlist.agregarCancion(nuevaCancion)
        println("¿Desea agregar otro producto? (s/n) NOTA: si ingresa algo diferente a s o S se finaliza la compra")
        val respuesta = readLine().toString()
        if (respuesta != "s" && respuesta != "S") {
            continuar = false
        }

    }

    // Mostrar productos en el carrito
    playlist.mostrarInfo()


}

