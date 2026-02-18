/**
 * Ejercicio 2: Control de Flujo
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase ControlFlujo con un metodo ejemplo que muestra el
 * uso de estructuras de control de flujo como if, for, continue y break. El metodo toma un número
 * como entrada y realiza diferentes acciones dependiendo de su valor, demostrando cómo controlar el flujo de
 * ejecución del programa. El programa luego solicita al usuario que ingrese un número y ejecuta el metodo ejemplo con ese número.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo3expo

class ControlFlujo {
    fun ejemplo(numero: Int) {
        if (numero < 0) {
            println("Numero invalido")
            return
        }
        for (i in 1..numero) {
            if (i == 5) {
                println("Se salto el 5")
                continue
            }
            if (i == 8) {
                println("Se detuvo en el 8")
                break
            }
            println("Numero: $i")
        }
        println("Fin del programa")
    }
}

fun main() {
    val control = ControlFlujo()
    print("Ingrese un numero: ")
    val numero = readLine()!!.toInt()
    control.ejemplo(numero)
}