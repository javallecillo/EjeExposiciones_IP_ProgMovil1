/**
 * Ejercicio 3: Contador con For
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Contador con un metodo contar que utiliza
 * un bucle for para imprimir los números del 1 al número ingresado por el usuario.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class Contador {
    fun contar(numero: Int) {
        for (i in 1..numero) {
            println("Numero: $i")
        }
    }
}

fun main() {
    val contador = Contador()
    print("Ingrese un numero: ")
    val numero = readLine()!!.toInt()
    contador.contar(numero)
}