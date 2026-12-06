/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5.Tugas;

/**
 *
 * @author hi
 */
public class RekTabungan extends RekeningIN {
     private double bunga; 
     
    public RekTabungan(String nomorRekening, String namaPemilik, String pin, double saldo, double bunga) {
        super(nomorRekening, namaPemilik, pin, saldo);
        this.bunga = bunga;
    }


    public double setBunga() {
        return saldo * (bunga / 100);
    }

    public double getBunga() {
        return bunga;
    }
     
}
