package com.example.danza.data.repository


import com.example.danza.domain.model.ClaseDanza
import com.example.danza.domain.model.RetroalimentacionArtistica
import com.example.danza.domain.repository.DanzaRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

// La UI nunca debe saber de dónde vienen estos datos [cite: 84]
class DanzaRepositoryImpl @Inject constructor(
    // private val api: DanzaApiService, (Simulado)
    // private val dao: DanzaDao         (Simulado)
) : DanzaRepository {

    override fun getClases(): Flow<List<ClaseDanza>> = flow {
        // Simulación: 1. Emitir caché local (Room) para offline [cite: 88, 91]
        // emit(dao.getClases())

        // Simulación: 2. Fetch de la API y guardar en caché local
        // val remoteData = api.getClases()
        // dao.saveClases(remoteData)
        // emit(remoteData)
    }

    override fun getProgresoHistorico(estudianteId: String): Flow<List<RetroalimentacionArtistica>> = flow {
        // Simulación de retraso de red
        delay(2000)
        // Simulación de datos vacíos (Aún no hay datos descargados) [cite: 96]
        emit(emptyList())
    }
}