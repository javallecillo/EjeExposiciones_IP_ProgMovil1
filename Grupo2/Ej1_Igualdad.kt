/**
 * Ejercicio 1: Igualdad
 * Fecha: 16/06/2024
 * Descripción: El programa verifica si el número ingresado por el usuario es
 * igual al número secreto y muestra el resultado.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo2expo

class NumeroSecreto {
    private val numeroSecreto = 7

    fun verificarNumero(numero: Int): Boolean {
        return numero == numeroSecreto
    }

}

fun main() {
    val juego = NumeroSecreto()
    println("Ingrese su numero: ")
    val num = readln().toInt()
    println("El numero que usted ingreso: ${juego.verificarNumero(num)}")
    println("El numero correcto es: ${juego.verificarNumero(num)}")

}