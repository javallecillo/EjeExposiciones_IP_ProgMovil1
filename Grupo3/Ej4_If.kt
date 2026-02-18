/**
 * Ejercicio 4: If
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Evaluador con un metodo evaluarNumero que
 * toma un número entero como entrada y devuelve una cadena indicando si el número es positivo o negativo
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class Evaluador {
    fun evaluarNumero(numero: Int): String {
        if (numero >= 0) {
            return "El numero es positivo"
        }
        return "El numero es negativo"
    }
}

fun main() {
    val evaluador = Evaluador()

    print("Ingrese un numero: ")
    val numero = readLine()!!.toInt()
    val resultado = evaluador.evaluarNumero(numero)
    println(resultado)
}