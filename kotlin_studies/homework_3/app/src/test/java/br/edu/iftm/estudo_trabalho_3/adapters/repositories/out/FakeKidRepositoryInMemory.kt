package br.edu.iftm.estudo_trabalho_3.adapters.repositories.out

import br.edu.iftm.estudo_trabalho_3.domain.Kid
import br.edu.iftm.estudo_trabalho_3.application.ports.KidRepository

class FakeKidRepositoryInMemory(private val kid_list: List<Kid>) : KidRepository{

    override suspend fun save(kid: Kid): Long {
        TODO()
    }

    override suspend fun delete_by_kid_cpf(cpf: String) {
        TODO("Not yet implemented")
    }

    override suspend fun update(kid: Kid): Long {
        TODO("Not yet implemented")
    }

    override suspend fun search_by_kid_cpf(cpf: String): Kid {
        TODO("Not yet implemented")
    }

    override suspend fun search_by_kid_parent_cpf(kid_parent_cpf: String): Kid {
        TODO("Not yet implemented")
    }

    override suspend fun search_all(): List<Kid> {
        return this.kid_list
    }
}