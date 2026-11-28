package br.edu.iftm.estudo_trabalho_3.application.use_cases

import br.edu.iftm.estudo_trabalho_3.application.ports.KidRepository
import br.edu.iftm.estudo_trabalho_3.domain.Kid

class CalcKids {

    private lateinit var kid_repository: KidRepository



    suspend fun exec(): Int{
        val kid_list: List<Kid> = kid_repository.search_all()
        val kid_iterator: Iterator<Kid> = kid_list.iterator()
        var count: Int = 0
        while (kid_iterator.hasNext()){
            kid_iterator?.next()
            count++
        }

        return count
    }
}