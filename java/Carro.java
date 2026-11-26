/*Carro estende Veiculos e depois disso,clicar em cima da luainha e clicar ba primeira opção 
sempre que criar atributos usar private String e um ponto e virgula.

 */
package SistemacadastroVeículo;


public class Carro extends Veiculo  {
    private String quantidadePortas;
    
    public Carro(String marca, String modelo,String quantidadePortas) {
        super(marca, modelo);
        this.quantidadePortas =quantidadePortas;
        
    }

    public String getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(String quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }
    //Polimorfismo
    //Selecionar ALT + Insert e é segunda opção de baixo para cima
    //Override method
    // o get é modelo de encapsulamento para colocar em outra pasta 
    @Override
    public void exibiDados() {
        System.out.println("=====CADASTRO=====");
        System.out.println("Marca :" + getMarca());
        System.out.println("Modelo :" + getModelo());
        System.out.println("Quantidade de Portas :"+ quantidadePortas );
        
    }
    
}

