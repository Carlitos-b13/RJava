/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Posicion {
    private float x;
    private float y;
    
    public Posicion(int x, int y){
        this.x = x;
        this.y = y;
    }
    
    public Posicion(){
        this(0,0);
    }
    
    public float getX(){
        return x;
    }
    
    public float getY(){
        return y;
    }
}
