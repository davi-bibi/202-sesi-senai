/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SistemacadastroVeículo;


public class SistemacadastroVeículo {

  
    public static void main(String[] args) {
        Carro Carro1 = new Carro (
        "Hyundai",
                "creta",
                "4"     );
         Caminhao Caminhao1 = new Caminhao (
        "volvo",
                "FH 600",
                54000.3    );
            
    Carro1.exibiDados();
   
    System.out.println();
  
    Caminhao1.exibiDados();  
}}
