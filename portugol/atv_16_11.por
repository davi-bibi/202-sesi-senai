programa {
  funcao inicio() {
    cadeia nomes[] = {"Ana","Lucas","Marcos","Luan","Elisa"}
    cadeia nomeBusca
    inteiro i

    escreva("Informe o nome para pesquisar:")
    leia(nomeBusca)


    para(i =0;i <=5;i++){
      se(nomeBusca == nomes[i])
      escreva("nome encotrado na posição: ",i)}
  
  
  
  }
}
