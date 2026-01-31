/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

public class Dimension {
    private int vertical;
    private int horizontal;
    
    public Dimension(){
        this(0,0);
    }
    
    public Dimension(int w, int h){
        this.vertical = h;
        this.horizontal = w;
    }
    
    public int getVertical(){
        return vertical;
    }
    
    public int getHorizontal(){
        return horizontal;
    }
}