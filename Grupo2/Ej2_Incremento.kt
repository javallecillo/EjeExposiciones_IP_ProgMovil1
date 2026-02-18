/**
 * Ejercicio 2: Incremento
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Contador con un número inicial
 * de 8 y un metodo para incrementarlo.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo2expo

class Contador {
    var numero: Int = 8

    fun incrementar() {
        numero++
    }
}

fun main() {
    val contador = Contador()
    println("Valor inicial: ${contador.numero}")
    contador.incrementar()
    println("Valor despues de incrementar: ${contador.numero}")
}