/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author hi
 */
public class RekeningSC {
    protected String nomorRekening;
    protected String namaPemilik;
    protected double Saldo;
    
    public RekeningSC(String noRek, String nama, double Saldo){
    this.nomorRekening=noRek;
    this.namaPemilik=nama;
    this.Saldo=Saldo;
    }
    
    public void setor(double jumlah){
    Saldo += jumlah;
    }
    
    public void tarik(double jumlah){
        if(jumlah <= Saldo){
            Saldo-=jumlah;
        }else{
            System.out.println("Saldo tidak mencukupi");
        }
    }
    public double getsaldo(){
        return Saldo;
    }
}
