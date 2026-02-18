/**
 * Ejercicio 6: When
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase DiaSemana con un metodo obtenerDia que
 * toma un número entero del 1 al 7 como entrada y devuelve el nombre del día de la semana correspondiente.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class DiaSemana {
    fun obtenerDia(numero: Int): String {
        return when (numero) {
            1 -> "Lunes"
            2 -> "Martes"
            3 -> "Miercoles"
            4 -> "Jueves"
            5 -> "Viernes"
            6 -> "Sabado"
            7 -> "Domingo"
            else -> "Numero invalido"
        }
    }
}

fun main() {
    val dia = DiaSemana()
    print("Ingrese un numero del 1 al 7 para determinar el dia de la semana: ")

    val numero = readLine()!!.toInt()

    val resultado = dia.obtenerDia(numero)

    println(resultado)
}