package br.edu.iftm.estudo_trabalho_3.application.ports

import br.edu.iftm.estudo_trabalho_3.domain.Kid

interface KidRepository{

    suspend fun save(kid: Kid): Long
    suspend fun delete_by_kid_cpf(cpf: String)
    suspend fun update(kid: Kid): Long
    suspend fun search_by_kid_cpf(cpf: String): Kid
    suspend fun search_by_kid_parent_cpf(kid_parent_cpf: String): Kid

    suspend fun search_all(): List<Kid>

}