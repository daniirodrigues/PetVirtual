class VirtualPet(val nome: String) {
    var nivelDeFome = 50
    var nivelFelicidade = 50
    var nivelCansaco = 50
    var cansaco = 0
    var idade = 0
    var banheiro = 0
    var sujeira = 0
    var Descansar = 50

    fun alimentar() {
        nivelDeFome -= 10
        if (nivelDeFome < 0) nivelDeFome = 0
        println("$nome Tamagochi Foi Alimentado. O nível de fome diminuiu. ")
        banheiro = nivelDeFome
        println("$nome Tamagochi Está com vontade de foi ao banheiro.")
    }

    fun brincar() {
        nivelFelicidade += 10
        if (nivelFelicidade > 100) nivelFelicidade = 100
        println("$nome Tamagochi Está brincando e se sentindo mais feliz.")
        sujeira = nivelFelicidade
        println("$nome Tamagochi brincou demais e se sujou todo.")
    }

    fun verificarStatusfull() {
        println("Status atual de $nome Tamagochi:")
        println("Nível de fome: $nivelDeFome")
        println("Nivel de felicidade: $nivelFelicidade")
        println("Nivel de cansaço: $nivelCansaco")
        println("Idade: $idade")
    }

    fun cansaco() {
        nivelCansaco += 10
        if (nivelCansaco > 100) nivelCansaco = 100
        nivelCansaco -= 5
        println("$nome Tamagochi brincou muito e ficou cansado(a). $nome Tamagochi está descansando.")
    }

    fun descansar(entrada: Int = 10, saida: Int = 2) {
        val calculo = entrada - saida
        Descansar = 8
        println("$nome Tamagochi está completamente descansado(a)")
        Descansar -= calculo
        if (Descansar < 8) Descansar = -8
        println("$nome Tamagochi descansou menos ao que esperado")
    }

    fun idade() {
        idade += 1
        println("$nome Tamagochi ficou mais velho, Agora tem $idade anos!")
    }

    fun banheiro() {
        banheiro = 0
        println("$nome Tamagochi se alimentou demais e agora está com vontade de ir ao banheiro")
    }

    fun sujeira() {
        println("$nome Tamagochi brincou demais e agora deixou tudo sujo.")
    }

    fun limitePet() {
        if (banheiro > nivelDeFome && sujeira > nivelFelicidade) {
            println("Jogador perdeu.")
        }
    }

    fun passarTempo() {
        nivelDeFome += 3
        if (nivelDeFome > 100) nivelDeFome = 100

        nivelFelicidade -= 33
        if (nivelFelicidade < 0) nivelFelicidade = 0

        nivelCansaco += 10
        if (nivelCansaco > 100) nivelCansaco = 100

        idade += 1

        println("$nome Tamagochi está ficando mais fome e menos feliz com o passar do tempo.")

        if (nivelDeFome >= 100 || nivelCansaco >= 100 || nivelFelicidade <= 0) {
            println("Você perdeu! $nome Tamagochi chegou ao limite.")
            kotlin.system.exitProcess(0)
        }

        if (idade >= 50) {
            println("Parabéns! $nome Tamagochi chegou à idade 50. Você venceu!")
            kotlin.system.exitProcess(0)
        }
    }
}

fun main() {
    println("Bem-vindo ao Simulador de Animal de Estimação Virtual!")
    println("Digite o nome do seu animal de estimação:")
    val nomePet = readLine() ?: "Baltazar Guilherme Tenório"
    val pet = VirtualPet(nomePet)

    while (true) {
        println("\nEscolha uma ação:")
        println("1. Alimentar $nomePet Tamagochi")
        println("2. Brincar com $nomePet Tamagochi")
        println("3. Verificar o status de $nomePet Tamagochi")
        println("4. Cansaço $nomePet Tamagochi")
        println("5. Idade $nomePet Tamagochi")
        println("6. Descanço $nomePet Tamagochi")
        println("7. Banheiro $nomePet Tamagochi")
        println("8. Sair do jogo")

        val escolha = readLine()?.toIntOrNull() ?: continue

        when (escolha) {
            1 -> pet.alimentar()
            2 -> pet.brincar()
            3 -> pet.verificarStatusfull()
            4 -> pet.cansaco()
            5 -> pet.idade()
            6 -> pet.descansar()
            7 -> pet.banheiro()
            8 -> {
                println("Saindo do Simulador de Animal de Estimação Virtual Adeus!")
                return
            }
            else -> println("Escolha inválida Tente novamente!")
        }
        pet.passarTempo()
    }
}