programa {
  funcao inicio() {
    cadeia placaBusca
    escreva("informe o placa para pesquisar: ")
    leia(placaBusca)
    consultarVeiculo(placaBusca)
  }

  funcao consultarVeiculo(cadeia placa) {
    cadeia placas[] = {"ABC1D23","XYZ9K88","BRA2E19","QWE4R56","JKL7M89","MNO3P45","STU6V78","FGH1J23","ZXC8B90","RTY5U12"}
    inteiro ano[] = {2010, 2020, 2023, 2019, 2018,2022,2024,2021,2023}
    cadeia modelo[] = {"onix", "Hb20", "corolla", "civic", "gol","argo","compass","hilux","t-cross","mobi"}
    cadeia cor [] = {"Prata", "Branco ", "Preto", "Cinza", "Vermelho","Branco","Azul","Prata","Laranja","Preto"}
    inteiro i
    logico encotrado = falso 

    para (i = 0; i < 5; i++) {
      se (placas[i] == placa) {
        escreva("Dados da pessoa" +
          "\n placa: ", placas[i]+
          "\n ano: ", ano[i]+
          "\n modelo: ", modelo[i]+
          "\n cor:",cor[i])
        encotrado = verdadeiro
      }
    }

    se (encotrado == falso) {
      escreva("Cadastro não localizado!")
    }
  }}
