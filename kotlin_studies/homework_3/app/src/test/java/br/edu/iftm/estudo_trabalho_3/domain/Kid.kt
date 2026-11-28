package br.edu.iftm.estudo_trabalho_3.domain

data class Kid(
    var kid_cpf: String = "",
    var kid_parent_cpf: String = "",
    var kid_name: String = "",
    var kid_parent_email: String = "",
    var kid_parent_tel: String = "",
    var kid_age: Int = 0,
    var kid_parent_name: String = "",
    var kid_professional_name: String = ""
){

}
