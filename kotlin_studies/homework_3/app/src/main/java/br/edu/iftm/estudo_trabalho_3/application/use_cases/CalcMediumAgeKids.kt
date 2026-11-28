package br.edu.iftm.estudo_trabalho_3.application.use_cases

import br.edu.iftm.estudo_trabalho_3.application.ports.KidRepository

class CalcMediumAgeKids(private val kid_repository: KidRepository) {

    suspend fun exec(): Double{
        val list_kid = kid_repository.search_all()
        var count = 0.0
        var ageSum = 0.0
        for (kid in list_kid){
            ageSum += kid.kid_age
            count++
        }
        return ageSum/count
    }
}