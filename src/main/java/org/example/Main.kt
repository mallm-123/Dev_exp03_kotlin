package org.example

fun main() {
    val result = addNumbers(10.0, 5.0)
    println("Result = $result")
}

fun addNumbers(a: Double, b: Double): Double {
    return a + b
}