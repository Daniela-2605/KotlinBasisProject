package edu.unicatolica.kotlin

fun main() {
    print("Ingrese el número de estudiantes: ")
    val totalEstudiantes = readLine()!!.toInt()

    val notas = mutableListOf<Double>()

    for (i in 1..totalEstudiantes) {
        print("Nota del estudiante $i (1.0 a 5.0): ")
        val nota = readLine()!!.toDouble()
        notas.add(nota)
    }

    val promedio = notas.average()
    val aprobados = notas.count { it >= 3.0 }
    val reprobados = notas.count { it < 3.0 }
    val notaMaxima = notas.maxOrNull() ?: 1.0
    val notaMinima = notas.minOrNull() ?: 1.0

    val clasificacion = when {
        promedio >= 4.5 -> "Excelente"
        promedio >= 4.0 -> "Muy bien"
        promedio >= 3.0 -> "Aprobado"
        else -> "Reprobado"
    }

    println("\n--- Resultados ---")
    println("Promedio: %.2f".format(promedio))
    println("Aprobados: $aprobados")
    println("Reprobados: $reprobados")
    println("Nota máxima: %.2f".format(notaMaxima))
    println("Nota mínima: %.2f".format(notaMinima))
    println("Clasificación del promedio: $clasificacion")
}
