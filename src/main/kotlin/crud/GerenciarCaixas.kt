package org.example.crud

import org.example.classes.CaixaDAgua
import org.example.enumeradores.Material
import java.sql.ResultSet

val conectar = EntidadeJDBC(
    url = "jdbc:postgresql://localhost:5432/aula",
    usuario = "postgres",
    senha = "postgres",
)

fun criarTabelaCaixa() {

    //coloque o nome da tabela o mesmo nome da entidade
    val sql = "CREATE TABLE IF NOT EXISTS CaixaDAgua " +
            " (id serial NOT NULL PRIMARY KEY, " +
            " material varchar (255)," + //enum serão string no banco
            " capacidade float," +
            " cor varchar(255)," +
            " peso varchar(255)," + // bigDecimal no banco sera String
            " preço float," +
            " altura float," +
            " profundidade float," +
            " largura float" +
            ")"

    val banco = conectar.conectarComBanco()
    val enviarParaBanco = banco!!.createStatement().execute(sql)//o !! fala que a variavel nunca sera nula

    println(enviarParaBanco)// se retornar false ou 1 deu certo

    banco.close()//encerra a conexao com o banco
}

fun cadastrarCaixa(id : Int) {

    println("Escolha o material do qual a caixa é composta")
    println("1 - Plastico")
    println("2 - PVC")
    println("3 - Metal")
    println("4 - Argamassa")
    val opcao = readln().toInt()

    var material: Material

    when (opcao) {
        1 -> material = Material.PLASTICO
        2 -> material = Material.PVC
        3 -> material = Material.METAL
        4 -> material = Material.ARGAMASSA
        else -> material = Material.PLASTICO
    }

    println("Capacidade da caixa em litros")
    val capacidade = readln().toDouble()

    println("Qual a cor da caixa?")
    val cor = readln()

    println("Qual o peso da caixa")
    val peso = readln().toDouble()

    println("Qual o preço da caixa")
    val preco = readln().toBigDecimal()

    println("Qual a altura da caixa")
    val altura = readln().toDouble()

    println("Qual a profundidade da caixa")
    val profundidade = readln().toDouble()

    println("Qual a largura da caixa")
    val largura = readln().toDouble()


    //salvar as variaveis agora dentro da classe
    val c = CaixaDAgua(
        material = material,
        capacidade = capacidade,
        cor = cor,
        peso = peso,
        preco = preco,
        altura = altura,
        profundidade = profundidade,
        largura = largura
    )

    val banco = conectar.conectarComBanco()!!
    if(id == 0){
   val salvar = banco.prepareStatement(
            "INSERT INTO CaixaDAgua" +
                    " (material, capacidade, cor, peso, preço, " +
                    " altura, profundidade, largura)" +
                    " VALUES (?,?,?,?,?,?,?,?)"
        )

        salvar.setString(1, c.material.name)//ENUM DEVE SEMPRE USAR O .NAME
        salvar.setDouble(2, c.capacidade!!)//atributos nulos devem ser seguidos de !!
        salvar.setString(3, c.cor)
        salvar.setDouble(4, c.peso)
        salvar.setDouble(5, c.preco.toDouble())// no banco bigDecimal é uma string
        salvar.setDouble(6, c.altura)
        salvar.setDouble(7, c.profundidade)
        salvar.setDouble(8, c.largura)
        salvar.executeUpdate()// issa fara o commit no banco
        salvar.close()
    }else{
        val sql = "UPDATE FROM Caixadagua SET " +
                " material = ?," +
                " capacidade = ?," +
                " cor = ?," +
                " peso = ?," +
                " preço = ?," +
                " altura = ?," +
                " profundidade = ?," +
                " largura = ? " +
                "WHERE id = ?"

        val editar = banco.prepareStatement(sql)
        editar.setInt(9, id)
        editar.setString(1, c.material.name)//ENUM DEVE SEMPRE USAR O .NAME
        editar.setDouble(2, c.capacidade!!)//atributos nulos devem ser seguidos de !!
        editar.setString(3, c.cor)
        editar.setDouble(4, c.peso)
        editar.setString(5, c.preco.toString())// no banco bigDecimal é uma string
        editar.setDouble(6, c.altura)
        editar.setDouble(7, c.profundidade)
        editar.setDouble(8, c.largura)
        editar.executeUpdate()// issa fara o commit no banco
        editar.close()
    }
    banco.close()//fecha a transação
}

fun editarCaixa() {
    println("Digite o ID que deseja editar")

    var id = readln().toInt()
    val banco = conectar.conectarComBanco()
    val sqlBusca = "SELECT * FROM Caixadagua WHERE id = ?"
    val resultado = banco!!.prepareStatement(sqlBusca)
    resultado.setInt(1, id)
    val retorno = resultado.executeQuery()

    while (retorno.next()) {
        println("--------------------------------------------------")
        println("Id: ${retorno.getString("id")}")
        id = retorno.getString("id").toInt()//o ID da caixa que sera editado
        println("Material: ${retorno.getString("material")}")
        println("Capacidade: ${retorno.getString("capacidade")}")
        println("Cor: ${retorno.getString("cor")}")
        println("Peso: ${retorno.getString("peso")}")
        println("Preço: ${retorno.getString("preço")}")//Atividade 2 das questões extras
        println("Altura: ${retorno.getString("altura")}")
        println("Profundidade: ${retorno.getString("profundidade")}")
        println("Largura: ${retorno.getString("largura")}")
    }

    println("Faça suas alterações: ")
    cadastrarCaixa(id)
    banco.close()
}

fun listarCaixas() {
    val banco = conectar.conectarComBanco()
    val sql = "SELECT * FROM Caixadagua"
    //apos consultar o banco usando um SQL junto da função executeQuary
    //A consulta, se assertiva, retorna um array de respostas
    val resultado : ResultSet = banco!!.createStatement().executeQuery(sql)

    while (resultado.next()) {
        //Para cada pesquisa use o nome que esta no banco
        println("--------------------------------------------------")
        println("Id: ${resultado.getString("id")}")
        println("Material: ${resultado.getString( "material")}")
        println("Capacidade: ${resultado.getString( "capacidade")}")
        println("Cor: ${resultado.getString( "cor")}")
        println("Peso: ${resultado.getString( "peso")}")
        println("Preço: ${resultado.getString( "preço")}")
        println("Altura: ${resultado.getString( "altura")}")
        println("Profundidade: ${resultado.getString( "profundidade")}")
        println("Largura: ${resultado.getString( "largura")}")
    }
    banco.close()
}

fun excluirCaixa() {
    println("Digite o ID que deseja excluir")

    val id = readln().toInt()
    val banco = conectar.conectarComBanco()
    val sqlBusca = "SELECT *FROM Caixadagua WHERE id = ?"
    val resultado = banco!!.prepareStatement(sqlBusca)
        resultado.setInt(1, id)
    val retorno = resultado.executeQuery()

    while (retorno.next()) {
        println("--------------------------------------------------")
        println("Id: ${retorno.getString("id")}")
        println("Material: ${retorno.getString("material")}")
        println("Capacidade: ${retorno.getString("capacidade")}")
        println("Cor: ${retorno.getString("cor")}")
        println("Peso: ${retorno.getString("peso")}")
        println("Preço: ${retorno.getString("preço")}")
        println("Altura: ${retorno.getString("altura")}")
        println("Profundidade: ${retorno.getString("profundidade")}")
        println("Largura: ${retorno.getString("largura")}")
    }


    println("Tem certeza que deseja excluir esse registro")
    val resposta = readln().lowercase()
    when (resposta) {
        "sim" -> {
            val deletar = banco.prepareStatement("DELETE FROM Caixadagua WHERE id = ?")
                deletar.setInt(1, id)
                deletar.executeUpdate()
        }
        else->{
            println("Operação cancelada")
        }
    }
    retorno.close()
    resultado.close()
    banco.close()
}