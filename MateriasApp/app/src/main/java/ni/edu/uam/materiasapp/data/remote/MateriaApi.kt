package ni.edu.uam.materiasapp.data.remote

import ni.edu.uam.materiasapp.data.model.Materia
import retrofit2.http.GET

interface MateriaApi {

    @GET("api/materias")
    suspend fun getMaterias(): List<Materia>
}