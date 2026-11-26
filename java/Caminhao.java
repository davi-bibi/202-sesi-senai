/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SistemacadastroVeículo;


public class Caminhao extends Veiculo{
    private double carga;
    public Caminhao(String marca, String modelo,double carga) {
        super(marca, modelo);
        this.carga = carga;
        
    }

    public double getCarga() {
        return carga;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }
    @Override
    public void exibiDados() {
        System.out.println("=====CADASTRO CAMINHÃO=====");
        System.out.println("Marca :" + getMarca());
        System.out.println("Modelo :" + getModelo());
        System.out.println("A carga (sim ou não) :"+ carga );
       }
}
