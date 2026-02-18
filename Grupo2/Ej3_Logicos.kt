/**
 * Ejercicio 3: Operadores Lógicos
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Rango con métodos para verificar si un número está
 * en un rango específico utilizando operadores lógicos AND, OR y NOT.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo2expo

class Rango {
    fun estaEnRango(numero: Int): Boolean {
        return numero > 10 && numero < 20
    }

    fun estaFueraDeRango(numero: Int): Boolean {
        return numero < 10 || numero > 20
    }

    fun noEstaEnRango(numero: Int): Boolean {
        return !(numero > 10 && numero < 20)
    }
}

fun main() {
    val verificador = Rango()

    println("\n------ AND ------")
    println("Esta en el rango (10-20)?: ${verificador.estaEnRango(15)}")

    println("\n------ OR ------")
    println("Es menor que 10 o mayor que 20?: ${verificador.estaFueraDeRango(25)}")

    println("\n------ NOT ------")
    println("No esta en el rango (10-20)?: ${verificador.noEstaEnRango(15)}")
}