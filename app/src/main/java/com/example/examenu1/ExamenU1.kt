package com.example.examenu1

/**
 * Project: ExamenU1
 * From: com.example.examenu1
 * Created by: navah
 * On: 25/6/26
 * All rights reserved: 2026
 */

var RegistrarParticipantes = mutableListOf<String>()
var participantesRegistrados = mutableListOf<String>()
var puntosRegistrados = mutableListOf<Int>()

fun main() {
    var menuSeleccionado: Int?

    while (true) {
        mostrarMenu()
        println("Seleccione una Opción:")

        // Se usa toIntOrNull() para evitar que el programa truene si no se ingresa un número
        menuSeleccionado = readln().toIntOrNull()

        if (menuSeleccionado == null) {
            println("Por favor, ingrese un número válido.\n")
            continue
        }

        when (menuSeleccionado) {
            1 -> {
                while (true) {
                    println("Registrar Nombre: ")
                    val registrarNombre = readln().trim()

                    if (registrarNombre.isBlank()) {
                        println("Coloca un nombre válido.")
                        continue
                    } else if (registrarNombre in RegistrarParticipantes) {
                        println("Nombre ya existente.")
                        continue
                    }

                    RegistrarParticipantes.add(registrarNombre)
                    println("¿Registrar otro Participante? [S/n]")
                    val salirAlMenu = readln().uppercase().trim()

                    if (salirAlMenu == "N") {
                        break
                    }
                }
            }
            2 -> {
                while (true) {
                    println("Registra tus puntos:")
                    println("Nombre del Participante Registrado: ")
                    val participanteRegistrado = readln().trim()

                    if (participanteRegistrado.isBlank() || participanteRegistrado !in RegistrarParticipantes) {
                        println("No existe o no está registrado.")
                        println("¿Intentar de nuevo? [S/n]")
                        if (readln().uppercase().trim() == "N") break else continue
                    }

                    println("Ingrese Puntos: ")
                    val registrarPuntos = readln().toIntOrNull()

                    if (registrarPuntos != null && registrarPuntos >= 1) {
                        participantesRegistrados.add(participanteRegistrado)
                        puntosRegistrados.add(registrarPuntos)
                        println("Registrado con Éxito.")
                    } else {
                        println("Puntos No válidos (debe ser un número mayor o igual a 1).")
                    }

                    println("¿Registrar puntos a otro participante? [S/n]")
                    val salirAlMenuPuntos = readln().uppercase().trim()
                    if (salirAlMenuPuntos == "N") {
                        break
                    }
                }
            }
            3 -> {
                println("Nombre del participante a consultar: ")
                val nombreConsulta = readln().trim()
                if (nombreConsulta !in RegistrarParticipantes) {
                    println("Participante no encontrado.")
                    continue
                }
                val totalPuntosParticipante = sumarPuntosDe(nombreConsulta)
                println("\nNombre: $nombreConsulta")
                println("Total de puntos: $totalPuntosParticipante")
                println("Categoría: ${obtenerCategoria(totalPuntosParticipante)}\n")
            }
            4 -> {
                mostrarEstadisticasTorneo()
            }
            5 -> {
                println("Finalizando programa...")
                return
            }
            else -> println("Opción no válida.")
        }
    }
}

fun sumarPuntosDe(nombre: String): Int {
    var suma = 0
    for (i in 0 until participantesRegistrados.size) {
        if (participantesRegistrados[i] == nombre) {
            suma += puntosRegistrados[i]
        }
    }
    return suma
}

fun obtenerCategoria(puntos: Int): String {
    return when {
        puntos >= 1000 -> "Leyenda"
        puntos >= 500 -> "Experto"
        puntos >= 200 -> "Competidor"
        else -> "Novato"
    }
}

fun mostrarEstadisticasTorneo() {
    if (RegistrarParticipantes.isEmpty()) {
        println("No hay participantes registrados todavía.\n")
        return
    }

    val totalPuntosTorneo = calcularTotalPuntosTorneo()
    val promedioTorneo = totalPuntosTorneo.toDouble() / RegistrarParticipantes.size

    mostrarResumenGeneral(totalPuntosTorneo, promedioTorneo)
    mostrarMayorYMenor()
    mostrarConteoPorCategoria()
    mostrarSobrePromedio(promedioTorneo)
}

fun calcularTotalPuntosTorneo(): Int {
    var totalPuntosTorneo = 0
    for (nombre in RegistrarParticipantes) {
        totalPuntosTorneo += sumarPuntosDe(nombre)
    }
    return totalPuntosTorneo
}

fun mostrarResumenGeneral(totalPuntosTorneo: Int, promedioTorneo: Double) {
    println("\n===== Estadísticas del Torneo =====")
    println("Cantidad de participantes: ${RegistrarParticipantes.size}")
    println("Total de puntos acumulados: $totalPuntosTorneo")
    println("Promedio de puntos por participante: $promedioTorneo")
}

fun mostrarMayorYMenor() {
    var nombreMayor = RegistrarParticipantes[0]
    var puntosMayor = sumarPuntosDe(RegistrarParticipantes[0])
    var nombreMenor = RegistrarParticipantes[0]
    var puntosMenor = sumarPuntosDe(RegistrarParticipantes[0])

    for (nombre in RegistrarParticipantes) {
        val totalDeEste = sumarPuntosDe(nombre)
        if (totalDeEste > puntosMayor) {
            puntosMayor = totalDeEste
            nombreMayor = nombre
        }
        if (totalDeEste < puntosMenor) {
            puntosMenor = totalDeEste
            nombreMenor = nombre
        }
    }

    println("Mayor puntaje: $nombreMayor con $puntosMayor puntos")
    println("Menor puntaje: $nombreMenor con $puntosMenor puntos")
}

fun mostrarConteoPorCategoria() {
    var leyendas = 0
    var expertos = 0
    var competidores = 0
    var novatos = 0

    for (nombre in RegistrarParticipantes) {
        val totalDeEste = sumarPuntosDe(nombre)
        when (obtenerCategoria(totalDeEste)) {
            "Leyenda" -> leyendas++
            "Experto" -> expertos++
            "Competidor" -> competidores++
            "Novato" -> novatos++
        }
    }

    println("--- Participantes por categoría ---")
    println("Leyenda: $leyendas")
    println("Experto: $expertos")
    println("Competidor: $competidores")
    println("Novato: $novatos")
}

fun mostrarSobrePromedio(promedioTorneo: Double) {
    println("--- Participantes sobre el promedio ($promedioTorneo) ---")
    var nadieSobrePromedio = true
    for (nombre in RegistrarParticipantes) {
        val totalDeEste = sumarPuntosDe(nombre)
        if (totalDeEste > promedioTorneo) {
            println("$nombre: $totalDeEste puntos")
            nadieSobrePromedio = false
        }
    }
    if (nadieSobrePromedio) println("Ninguno")
    println("===================================\n")
}

fun mostrarMenu() {
    println("""
        1. Registrar Participante
        2. Registrar puntos
        3. Consultar participante
        4. Mostrar estadísticas del torneo
        5. Finalizar programa
    """.trimIndent())
}