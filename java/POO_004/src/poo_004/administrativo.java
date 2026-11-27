/*Carro estende Veiculos e depois disso,clicar em cima da luainha e clicar ba primeira opção 
sempre que criar atributos usar private String e um ponto e virgula.

 */
package poo_004;


public class administrativo extends Funcionario {
    private String setor;
     public administrativo(String nome, double salario,String setor) {
        super(nome, salario);
        this.setor =setor;
        }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
   
    
    @Override
    public void exibiDados() {
         System.out.println("nome :" + getNome());
        System.out.println("salario :" + getSalario());
        System.out.println("o setor selecionado :"+ setor );
        
    }
    
}

