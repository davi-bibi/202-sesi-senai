
package poo_004;


public class SistemaFuncionario {

  
    public static void main(String[] args) {
        Tecnico Tecnico1 = new Tecnico (
        "seba",
                1200,
                "vendas");
        administrativo administrativo1 = new administrativo(
                "seba",
                 1200,
                "marketing" );
        
            
    Tecnico1.exibiDados();
   System.out.println();
    administrativo1.exibiDados();
    }}
