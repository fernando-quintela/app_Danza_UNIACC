package com.example.danza.domain.model

data class Estudiante(
    val id: String,
    val nombre: String,
    val nivelTecnico: String,
    val historialClases: List<String>
) // [cite: 80]

data class ClaseDanza(
    val id: String,
    val disciplina: String,
    val duracion: Int,
    val sala: String,
    val profesor: String
) // [cite: 80]

data class RegistroAsistencia(
    val estudianteId: String,
    val claseId: String,
    val fecha: Long,
    val estado: EstadoAsistencia
) // [cite: 80]

enum class EstadoAsistencia {
    ASISTIO, ATRASO, AUSENTE, LESION, OBSERVACION_MEDICA // [cite: 33, 34]
}

data class RetroalimentacionArtistica(
    val id: String,
    val estudianteId: String,
    val claseId: String,
    val correccionesTecnicas: String, // ej: "problemas de eje en piruetas" [cite: 36, 41]
    val observacionesPosturales: String, // [cite: 38]
    val observacionesExpresivas: String // [cite: 39]
)