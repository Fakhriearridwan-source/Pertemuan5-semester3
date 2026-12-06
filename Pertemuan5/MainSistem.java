/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5;

/**
 *
 * @author hi
 */
public class MainSistem {
    public static void main(String[] args) {
        RekeningTabungan tabungan = new RekeningTabungan("001", "Budi", 1_000.000, 2.5);
        
        tabungan.setor(500_000);
        tabungan.tarik(200_000);
        
        double bunga=tabungan.hitungbunga();
        
        System.out.println("Saldo akhir anda : Rp" + tabungan.getSaldo());
        System.out.println("Bunga (2.5%) : Rp" + tabungan.getbunga());
    }
}
