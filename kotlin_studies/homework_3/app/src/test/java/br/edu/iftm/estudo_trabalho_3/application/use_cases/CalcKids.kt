package br.edu.iftm.estudo_trabalho_3.application.use_cases

import br.edu.iftm.estudo_trabalho_3.application.ports.KidRepository
import br.edu.iftm.estudo_trabalho_3.domain.Kid
import kotlinx.coroutines.runBlocking

class CalcKids(private val kid_repository: KidRepository) {

    suspend fun exec(): Int {
        var count = 0
        val kid_list: List<Kid> = kid_repository.search_all()
        val kid_iterator: Iterator<Kid> = kid_list.iterator()
        while (kid_iterator.hasNext()){
            kid_iterator.next()
            count++
        }
        return count
    }
}