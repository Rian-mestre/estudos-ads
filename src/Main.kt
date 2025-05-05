import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Calendar

val expressaoRegular =  Regex("[0-5]")

//Variavel Global
//Instância de um lista mutável vazia
var listaConvidados : MutableList<Convidado> = mutableListOf<Convidado>()
val lista = mutableListOf("b", "a", "c", "e", "d")


fun main() {
    val i = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)


    println(i)
    menu()
}

private fun menu(){
    do{
        println("--- MENU ---")
        println("1- CADASTRAR")
        println("2- LISTAR")
        println("3- EDITAR")
        println("4- EXCLUIR")
        println("5- BUSCA")
        println("0- SAIR")
        val opcao = readln()//Aqui precisa ser String
        //por causa do REGEX

        if (expressaoRegular.matches(opcao)){
            when (opcao.toInt()) {
                1 -> {
                    println("Cadastrando...")
                    cadastrar()
                }

                2 -> {
                    println("Listando...")
                    listar()
                }

                3 -> {
                    println("Editando...")
                    editar()
                }

                4 -> {
                    println("Excluindo...")
                    excluir()
                }

                5 -> {
                    println("Buscando...")
                    busca()
                }

                0 -> print("Saindo")
            }
        } else{
            println("\n\n\nOpção inválida")
        }

    }while(opcao != "0")//PRECISA SER STRING!
}

//QUESTÃO 1 - Valida para que o usuario
//somente digite LETRAS para escrever o nome
private fun cadastrar(){
    //Instância
    var convidado = Convidado()
 do {
     print("Qual o seu nome? ")
     val nome = readln()
     if (nome.matches(Regex("^[A-Za-zÀ-ú\\s]+\$"))){
         convidado.nome = nome
         break
     } else {
         println("Nome invalido, Digite apenas letras.")
     }
 } while (true)

    print("Qual vai ser o presente? ")
    //val presente = readln()
    convidado.presente = readln()

    print("Qual sua restrição alimentar? ")
    //val alimento = readln()
    convidado.alimentar = readln()

    listaConvidados.add(convidado)
}

/*fun algumaCoisa() : tipo esperasse que a função
* receba esse tipo no final dela com um return
* */
private fun listar() : String{
    var i = 0

    listaConvidados.sortBy {
        it.nome
    }

    if (validar()){
        listaConvidados.forEach { convidado ->
            print(
                "Posição: ${i++}" +
                        "Nome: ${convidado.nome}; " +
                        "Presente: ${convidado.presente} ; " +
                        "Restrição: ${convidado.alimentar}; " +
                        "Vai ir a festa? ${convidado.presenca} \n"
            )//FIM do PRINT
        }//FIM do FOREACH
    }//FIM do IF
    return "Listagem foi um sucesso"//esse é o meu retorna da função
}//FIM da FUNÇÃO LISTAR

/*QUESTÃO 2 - Validar para que a variavel posição seja sempre
numérica e a variavel resposta seja sempre "S" ou "N"*/
private fun editar() : Boolean{
    if(validar()){
        listar()
        var posicao: Int
        while (true) {
            println("Digite a posição a ser editada: ")
            val entrada = readln()
            if (entrada.matches(Regex("\\d+"))) {
                posicao = entrada.toInt()
                if (posicao in listaConvidados.indices) break
            }
            println("Posicao invalida")
        }

        var resposta: String
        while (true){
            println("O convidado vai? S/N")
            resposta = readln().uppercase()
            if (resposta == "S" || resposta == "N")break
            println("Resposta invaliuda Digite apenas S ou N.")
        }//FIM do WHEN
        listaConvidados[posicao].presenca = (resposta == "S")
    }//FIM do IF
    return true
}//FIM do EDITAR

/*QUESTÃO 3 - Validar para que a variavel posição seja sempre
numérica*/
private fun excluir(): Boolean{
    if(listaConvidados.isEmpty()) {
        listar()

        var posicao: Int
        while (true) {
            println("Qual posição você deseja remover: ")

            val entrada = readln()
            if (entrada.matches(Regex("\\d+"))){
                posicao = entrada.toInt()
            if (posicao in listaConvidados.indices) break
        }
        println("Posicao invalida")
    }
            listaConvidados.removeAt(posicao)
        println("Convidado excluido")
    }//FIM do IF
    return true
}//FIM do EXCLUIR

/*QUESTÃO 4 - Validar para que a variavel busca seja sempre
alfabética, ignora letras maiusculas e minusculas*/
private fun busca() {
    var i = 0//indice da lista
    print("Digite o nome da pessoa que você busca: ")
    val busca = readln()

    if (!busca.matches(Regex("^[A-Za-zÀ-ú\\s]+$"))) {
        println("busca invalida! Digite apenas letras.")
        return
    }
    listaConvidados.forEach { convidado ->
        if (convidado.nome.contains(busca, ignoreCase = true)) {
            println("Posição: $i, Nome: ${convidado.nome}")
        }
        i++
    }
}

private fun validar(): Boolean{
    if(listaConvidados.isEmpty()){
        println("Lista vazia! Finalizando...")
        return false
    }
    return true
}
