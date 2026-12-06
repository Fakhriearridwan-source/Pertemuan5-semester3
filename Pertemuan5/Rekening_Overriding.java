/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author hi
 */
public class Rekening_Overriding {
    protected double Saldo;
    
    public void tarik(double jumlah){
    Saldo-=jumlah;
        System.out.println("Tarik : Rp" + jumlah);
    }
}

class RekTabOv extends Rekening_Overriding{
    @Override
    public void tarik(double jumlah){
    double biayaAdmin = 2_500;
    Saldo -= (jumlah + biayaAdmin);
        System.out.println("Tarik : Rp" + jumlah + "Biaya Amin : Rp" + biayaAdmin);
    }
}
