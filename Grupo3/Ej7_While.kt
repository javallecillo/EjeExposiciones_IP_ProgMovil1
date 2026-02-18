/**
 * Ejercicio 7: Validación de Contraseña
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Validador con un metodo iniciarSesion que solicita al usuario que ingrese una contraseña.
 * El programa utiliza un bucle while para verificar si la contraseña ingresada es correcta (en este caso, "123").
 * Si la contraseña es incorrecta, el programa muestra un mensaje de error y solicita al usuario que intente nuevamente.
 * El bucle continúa hasta que se ingresa la contraseña correcta.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class Validador {
    fun iniciarSesion() {
        val claveCorrecta = "123"
        var clave = ""

        while (clave != claveCorrecta) {
            print("Ingrese la contrasenia: ")
            clave = readLine()!!
            if (clave != claveCorrecta) {
                println("Contrasenia incorrecta")
            }
        }
        println("Acceso permitido")
    }
}

fun main() {
    val login = Validador()
    login.iniciarSesion()
}