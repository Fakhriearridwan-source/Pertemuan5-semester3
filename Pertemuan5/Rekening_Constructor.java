/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author hi
 */

// induk
public class Rekening_Constructor {
    protected String nomorRekening;
    protected String namaPemilik;
    protected double Saldo;
    
    public Rekening_Constructor(String noRek, String nama, double Saldo){
    this.nomorRekening=noRek;
    this.namaPemilik=nama;
    this.Saldo=Saldo;
    }
    
}

//anak
class RekTabungan extends Rekening_Constructor{
     private double bunga;
    
    public RekTabungan(String noRek, String nama, double Saldo, double bunga){
    super(noRek, nama, Saldo);
    this.bunga=bunga;
    }

}