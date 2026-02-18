/**
 * Ejercicio 1: DoWhile
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Menu que muestra un menú de opciones al usuario utilizando un bucle do-while.
 * El menú permite al usuario seleccionar entre saludar o salir, y el programa responde en consecuencia.
 * El bucle se repite hasta que el usuario elige salir.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class Menu {

    fun mostrarMenu() {
        var opcion: Int
        do {
            println("---- MENU ----")
            println("1. Saludar")
            println("2. Salir")
            print("Seleccione: ")

            opcion = readLine()!!.toInt()

            when (opcion) {
                1 -> println("Hola usuario")
                2 -> println("Saliendo...")

                else -> println("Opcion incorrecta")
            }
        } while (opcion != 2)
    }
}

fun main() {
    val menu = Menu()
    menu.mostrarMenu()
}