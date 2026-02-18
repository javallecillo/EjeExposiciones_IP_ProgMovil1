/**
 * Ejercicio 5: Comparadores
 * Fecha: 16/06/2024
 * Descripción: El programa define una clase Comparaciones con métodos para comparar dos números
 * utilizando diferentes operadores de comparación (igualdad, desigualdad, mayor que, menor que,
 * mayor o igual, menor o igual). El programa luego muestra los resultados de estas comparaciones.
 * Autor: Jorge Vallecillo
 */

package com.noxcode.grupo2expo

class Comparaciones {
    fun esIgual(a: Int, b: Int): Boolean {
        return a == b
    }
    fun esDiferente(a: Int, b: Int): Boolean {
        return a != b
    }
    fun esMayor(a: Int, b: Int): Boolean {
        return a > b
    }
    fun esMenor(a: Int, b: Int): Boolean {
        return a < b
    }
    fun esMayorOIgual(a: Int, b: Int): Boolean {
        return a >= b
    }
    fun esMenorOIgual(a: Int, b: Int): Boolean {
        return a <= b
    }
}

fun main(){
    val comp = Comparaciones()
    print("Ingrese el valor de a: ")
    val a = readln().toInt()
    print("Ingrese el valor de b: ")
    val b = readln().toInt()

    println("Es a Igual que b: ${comp.esIgual(a,b)}")
    println("Es a Diferente que b: ${comp.esDiferente(a,b)}")
    println("Es a Mayor que b: ${comp.esMayor(a,b)}")
    println("Es a Menor que b: ${comp.esMenor(a,b)}")
    println("Es a Mayor o Igual que b: ${comp.esMayorOIgual(a,b)}")
    println("Es a Menor o Igual que b: ${comp.esMenorOIgual(a,b)}")
}