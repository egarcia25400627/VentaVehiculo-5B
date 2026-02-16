/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eriky
 */
public class Vehiculo {
    
    private String marca="";
    private double precio=0;
    private String motor="";
    
    public Vehiculo(String marca, double precio, String motor){
        this.marca=marca;
        this.precio=precio;
        this.motor=motor;
    }
    
    public String getMarca(){
        return this.marca;
    }
    
    public double getPrecio(){
        return this.precio;
    }
    
    public String getMotor(){
        return this.motor;
    }
    
    public void setMarca(String marca){
        this.marca=marca;
    }
    
    public void setPrecio(double precio){
        this.precio=precio;
    }
    
    public void setMotor(String motor){
        this.motor=motor;
    }
    
    @Override
   public String toString(){
       String cadena;
       cadena="La marca es: "+this.marca+"\n"+"el precio es: "+this.precio+"\n"+"el motor es :"+this.motor;
       return cadena;
   }
}
