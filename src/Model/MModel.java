/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author User
 */
public class MModel {
    private int ID;
    private String Name;
    private int Price;
    private int Stock;
    
    public MModel(int ID,String Name,int Price,int Stock){
        this.ID = ID;
        this.Name = Name;
        this.Price = Price;
        this.Stock = Stock;
    }
    public int getID(){
        return ID;
    }
    public String getName(){
        return Name;
    }
    public int getPrice(){
        return Price;
    }
    public int getStock(){
        return Stock;
    }
    public void setID(int ID){
         this.ID = ID;
    }
    public void setName(String Name){
        this.Name = Name;
        
    }
    public void setPrice(int Price){
        this.Price = Price;
    }
    public void setStock(int Stock){
        this.Stock = Stock;
    }
    
        
    
}
    

