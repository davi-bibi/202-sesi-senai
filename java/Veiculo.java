/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemacadastroVeículo;


public class Veiculo {
    private String marca;
    private String modelo;

      //Método construtor ALT + insert
    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void exibiDados(){
            //sout +TAB
        System.out.println("Marca: " +marca );
        System.out.println("Modelo: " +modelo);
    }
}
