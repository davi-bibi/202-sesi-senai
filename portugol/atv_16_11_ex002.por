programa {
  funcao inicio() {
    cadeia nomepessoa
    escreva("informe o nome para pesquisar: ")
    leia(nomepessoa)
    consultarPessoa(nomepessoa)
  }

  funcao consultarPessoa(cadeia nome) {
    cadeia nomes[] = {"Ana", "Lucas", "Marcos", "Luan", "Elisa"}
    inteiro idade[] = {18, 25, 15, 32, 47}
    cadeia cidades[] = {"ipumirim", "SEARA ", "ita", "ipira", "irani"}
    inteiro i
    logico encotrado = falso 

    para (i = 0; i < 5; i++) {
      se (nomes[i] == nome) {
        escreva("Dados da pessoa" +
          "\n nome: ", nomes[i],
          "\n idade: ", idade[i],
          "\n Cidade: ", cidades[i])
        encotrado = verdadeiro
      }
    }

    se (encotrado == falso) {
      escreva("Cadastro não localizado!")
    }
  }
}