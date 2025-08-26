/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author agude
 */
public class Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Punto p1= new Punto (3,4);
       p1.Imprimir();
       
       Punto p2=new Punto(5,3);
       p2.Imprimir();
       
       Linea L1= new Linea(p1,p2);
       L1.Imprimir();
       
      Circulo C1= new Circulo(p1,8);
      C1. Imprimir();
      
      Rectangulo R1=new Rectangulo(p1, 3,5);
      R1. Imprimir();
      
      Cuadrado CU1= new Cuadrado(p1,6);
      CU1.Imprimir();
      
      Punto3D P3=new Punto3D(3,5,7);
      P3.Imprimir();
      
              
       
       
       
    }
    
}
