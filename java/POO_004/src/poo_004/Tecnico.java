
package poo_004;


public class Tecnico extends Funcionario{
    private String especializacao;

    public Tecnico( String nome, double salario,String especializacao) {
        super(nome, salario);
        this.especializacao = especializacao;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }
    
    @Override
    public void exibiDados() {
        System.out.println("=====CADASTRO Tecnico=====");
        System.out.println("nome :" + getNome());
        System.out.println("salario :" + getSalario());
        System.out.println("A especializacao :"+ especializacao );
       }
}
