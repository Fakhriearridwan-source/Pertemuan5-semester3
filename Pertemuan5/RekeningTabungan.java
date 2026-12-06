/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author hi
 */
public class RekeningTabungan extends RekeningSC {
    private double bunga;
    
    public RekeningTabungan(String noRek, String nama, double Saldo, double bunga){
    super(noRek, nama, Saldo);
    this.bunga=bunga;
    }
    
    public double getSaldo(){
        return Saldo;
    }
    
    public double hitungbunga(){
        return getSaldo() * (bunga / 100);
    }
    
    public void setbunga(double bunga){
    this.bunga=bunga;
    }
    public double getbunga(){
        return bunga;
    }
}

