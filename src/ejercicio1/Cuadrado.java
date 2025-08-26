/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author agude
 */
public class Cuadrado {
    private Punto esquinaIzquierda;
    private int lado;
    
    public Cuadrado (Punto esquinaIzquierda,int lado){
        this.esquinaIzquierda=esquinaIzquierda;
        this.lado=lado;
    }

    public Punto getEsquinaIzquierda() {
        return esquinaIzquierda;
    }

    public void setEsquinaIzquierda(Punto esquinaIzquierda) {
        this.esquinaIzquierda = esquinaIzquierda;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }
    
    public void Imprimir(){
        System.out.println("Cuadrado: ");
        System.out.println("Esquina X= "+esquinaIzquierda.getX()+" Esquina Y= "+esquinaIzquierda.getY()+ " Lado= "+lado);
    }
    
   
    
}
