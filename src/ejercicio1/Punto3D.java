/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author agude
 */
public class Punto3D {
    private int x;
    private int y;
    private int z;
    
    public Punto3D(int x, int y , int z){
        this.x=x;
        this.y=y;
        this.z=z;
        
        
        
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }
    public void Imprimir(){
        System.out.println("Punto3D: ");
        System.out.println("X= "+x+" Y= "+y+" Z= "+z);
    }
}
