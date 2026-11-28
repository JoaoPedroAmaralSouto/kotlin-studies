package br.edu.iftm.estudo_trabalho_3.application.use_cases

import br.edu.iftm.estudo_trabalho_3.adapters.repositories.out.FakeKidRepositoryInMemory
import br.edu.iftm.estudo_trabalho_3.domain.Kid
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TestCalcMediumAgeKids {

    private val kid_repository_in_memory: FakeKidRepositoryInMemory = FakeKidRepositoryInMemory(
        listOf(Kid(kid_age = 10), Kid(kid_age = 5))
    )

    private val calcMediumAgeKids: CalcMediumAgeKids = CalcMediumAgeKids(kid_repository_in_memory)

    @Test
    fun shouldCalcMediumAge() = runBlocking{
        val medium = calcMediumAgeKids.exec()

        assertEquals(7.5, medium, 1e-9)
    }
}