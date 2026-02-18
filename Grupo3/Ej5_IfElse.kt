/**
 * Ejercicio 5: If-Else
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase MayorEdad con un metodo verificarEdad que
 * toma la edad de una persona como entrada y devuelve una cadena indicando si la persona es mayor
 * de edad (18 años o más) o menor de edad (menos de 18 años).
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class mayorEdad {
    fun verificarEdad(edad: Int): String {
        if (edad >= 18) {
            return "Eres mayor de edad"
        } else {
            return "Eres menor de edad"
        }
    }
}

fun main() {
    val persona = mayorEdad()
    print("Ingrese su edad: ")
    val edad = readLine()!!.toInt()
    val resultado = persona.verificarEdad(edad)
    println(resultado)
}