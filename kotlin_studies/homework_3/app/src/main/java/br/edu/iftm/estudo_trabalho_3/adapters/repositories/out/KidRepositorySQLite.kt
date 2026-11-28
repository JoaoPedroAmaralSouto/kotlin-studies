package br.edu.iftm.estudo_trabalho_3.adapters.repositories.out

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import br.edu.iftm.estudo_trabalho_3.application.ports.KidRepository
import br.edu.iftm.estudo_trabalho_3.domain.Kid

@Dao
interface KidRepositorySQLite: KidRepository {

    @Query("DELETE FROM kid_table WHERE kid_cpf = :cpf")
    override suspend fun delete_by_kid_cpf(cpf: String)

    @Insert
    override suspend fun save(kid: Kid): Long

    @Update
    override suspend fun update(kid: Kid): Long

    @Query("SELECT * FROM kid_table where kid_cpf = :cpf")
    override suspend fun search_by_kid_cpf(cpf: String): Kid

    @Query("SELECT * FROM kid_table where kid_parent_cpf = :kid_parent_cpf")
    override suspend fun search_by_kid_parent_cpf(kid_parent_cpf: String): Kid

    @Query("SELECT * FROM kid_table")
    override suspend fun search_all(): List<Kid>
}