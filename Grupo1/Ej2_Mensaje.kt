/**
 * Ejercicio 2: Mensaje
 * Fecha: 16/06/2024
 * Descripción: Ejemplo de clase para mostrar un mensaje con el nombre y edad de una persona
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo1expo

class Persona( val nombre:String, val edad:Int) {
    val mensaje = "Hola, mi nombre es $nombre y tengo $edad anios."
}

fun main() {
    val persona = Persona("Jorge", 20)
    println(persona.mensaje)
}