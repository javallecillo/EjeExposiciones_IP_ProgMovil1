/**
 * Ejercicio 3: Clases
 * Fecha: 16/06/2024
 * Descripción: Ejemplos de clase para calcular el área de un rectángulo
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo1expo

class calcularAreaRectangulo(val base: Double, val altura: Double) {

    fun calcularArea(): Double {
        return base * altura
    }

}

fun main() {
    val rectangulo = calcularAreaRectangulo(5.0, 3.0)
    println("El área del rectángulo es: ${rectangulo.calcularArea()}")
}