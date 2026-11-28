package br.edu.iftm.estudo_trabalho_3.application.use_cases

import br.edu.iftm.estudo_trabalho_3.adapters.repositories.out.FakeKidRepositoryInMemory
import br.edu.iftm.estudo_trabalho_3.domain.Kid
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test


class TestCalcKids {

    private val kid_repository_in_memory: FakeKidRepositoryInMemory = FakeKidRepositoryInMemory(
        listOf(Kid(), Kid())
    )
    private val calc_how_many_kids: CalcKids = CalcKids(kid_repository_in_memory)


    @Test
    fun should_return_three_when_there_are_three_kids() = runBlocking{
        val result = calc_how_many_kids.exec()

        assertEquals(2, result)
    }
}