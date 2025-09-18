package br.unipar.notafacil

var lista_de_pacotes: MutableList<Pacote> = mutableListOf()
var i: Int = 0

fun main() {
    var pacote: Pacote = Pacote("123", "nome", "local", false)
    lista_de_pacotes.add(pacote)

    pacote = Pacote("41241", "nome dois", "local dois", false)
    lista_de_pacotes.add(pacote)

    iniciarProcessos()
}

fun iniciarProcessos() {
    for (p in lista_de_pacotes) {
        i = 0
        iniciarProcesso(p)
    }
}

fun iniciarProcesso(p: Pacote) {
    var monitoramento = Monitoramento(p)
    var rastreio = Rastreio(p)

    while (i < 10) {
        monitoramento.monitorar()
        rastreio.rastrear()

        i++
    }
    p.status = true
    p.localizacao = "local final"

    monitoramento.monitorar()
    rastreio.rastrear()
}

class Rastreio (val p: Pacote) {

    fun rastrear() {
        println("A localização atual é ${p.localizacao}")
    }
}

class Monitoramento (val p: Pacote) {

    fun monitorar() {
        println("O status é ${p.status}")

    }
}

class Pacote(
    id : String,
    nome: String,
    localizacao: String,
    status: Boolean,
) {
    val id: String = id
    val nome: String = nome
    var localizacao: String = localizacao
    var status: Boolean = status
}