/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author agude
 */
public class Rectangulo {
    private Punto esquina;
    private int lado;
    private int lado1;
    public Rectangulo(Punto esquina, int lado,int lado1){
        this.esquina=esquina;
        this.lado=lado;
        this.lado1=lado1;
        
        
    }

    public Punto getEsquina() {
        return esquina;
    }

    public void setEsquina(Punto esquina) {
        this.esquina = esquina;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    public int getLado1() {
        return lado1;
    }

    public void setLado1(int lado1) {
        this.lado1 = lado1;
    } 
    public void Imprimir (){
        System.out.println("Rectangulo: ");
        System.out.println("Esquina: X= " +esquina.getX()+"; Y= "+esquina.getY()+"; Lado1= "+lado+"Lado2= "+lado1);
    }
   
}
