package com.example.danza.domain.repository

import com.example.danza.domain.model.ClaseDanza
import com.example.danza.domain.model.RetroalimentacionArtistica
import kotlinx.coroutines.flow.Flow

interface DanzaRepository {
    fun getClases(): Flow<List<ClaseDanza>> // [cite: 85]
    fun getProgresoHistorico(estudianteId: String): Flow<List<RetroalimentacionArtistica>>
}

