package org.example.crud

import java.sql.Connection
import java.sql.DriverManager

// anotar isos os 3 coisas essenciais para conectar no banco
class EntidadeJDBC(

    val url: String,
    val usuario: String,
    val senha: String

) {
    fun conectarComBanco(): Connection? {
        //quando precisa fazer algo que possa falhar
        try {
            val coneccao: Connection =
                DriverManager.getConnection(// cade banco seu drive
                    //quando a classe instanciar os atributos
                    this.url, this.usuario, this.senha
                )
            println("Conectou")
            return coneccao
        } catch (erro: Exception) {
            println(erro.printStackTrace())
        }
        return null
    }
}