/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author agude
 */
public class Circulo   {
    private Punto esquinaIzquierdo;
    private float radio;
    public Circulo( Punto esquinaIzquierdo, float radio ){
        this.esquinaIzquierdo= esquinaIzquierdo;
        this.radio=radio;
       
    }

    public Punto getIzquierdo() {
        return esquinaIzquierdo;
    }

    public void setIzquierdo(Punto esquinaIzquierdo) {
        this.esquinaIzquierdo = esquinaIzquierdo;
    }

    public float getRadio() {
        return radio;
    }

    public void setRadio(float radio) {
        this.radio = radio;
    }

    
public void Imprimir (){
    System.out.println("Circulo: ");
    System.out.println("Esqina: "+esquinaIzquierdo.getX()+esquinaIzquierdo.getY()+" Radio: "+ radio);
}
    
}
