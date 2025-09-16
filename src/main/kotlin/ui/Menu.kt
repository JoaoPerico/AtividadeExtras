package org.example.ui

import org.example.crud.cadastrarCaixa
import org.example.crud.editarCaixa
import org.example.crud.excluirCaixa
import org.example.crud.listarCaixas

fun menu(){

 do{
     println("1 - Cadastrar caixa D'Agua")
     println("2 - Editar caixa D'Agua")
     println("3 - Listar caixas D'Agua")
     println("4 - Excluir caixa D'Agua")
     println("0 - Sair")

     var opcao = readln().toInt()

     when(opcao){
         0 -> println("Saindo...")
         1 -> cadastrarCaixa(0)// sempre que for cadastrar uma caixa nova o id sera 0
         2 -> editarCaixa()
         3 -> listarCaixas()
         4 -> excluirCaixa()
         else -> println("Opção invalida!")
     }
 }while(opcao != 0 )
}
