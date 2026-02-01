package com.example.sestemedegestiondebank


// OFPPT – M210 : Programmer en Kotlin



// ----------- Classe Compte -----------
open class Compte(
    val code: String,
    protected var solde: Int = 0
) {
    open fun deposer(somme: Int) {
        solde += somme
    }

    open fun retirer(somme: Int) {
        solde -= somme
    }

    override fun toString(): String {
        return "Code: $code, Solde: $solde"
    }
}

// ----------- Classe CompteEpargne -----------
class CompteEpargne(
    code: String,
    solde: Int = 0
) : Compte(code, solde) {

    private val tauxInteret = 6

    fun calculInteret() {
        solde += solde * tauxInteret / 100
    }

    override fun deposer(somme: Int) {
        super.deposer(somme)
        calculInteret()
    }
}

// ----------- Classe ComptePayant -----------
class ComptePayant(
    code: String,
    solde: Int = 0
) : Compte(code, solde) {

    private val frais = 5

    override fun deposer(somme: Int) {
        solde += (somme - frais)
    }

    override fun retirer(somme: Int) {
        solde -= (somme + frais)
    }
}

// ----------- Programme Principal (Test) -----------
fun main() {
    val compte1 = Compte("C001")
    val compte2 = Compte("C002")

    compte1.deposer(1000)

    println(compte1)
    println(compte2)
}
