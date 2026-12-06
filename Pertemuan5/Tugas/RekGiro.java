/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5.Tugas;

/**
 *
 * @author hi
 */
public class RekGiro extends RekeningIN{
    private double limitTarik;
    
    
    public RekGiro(String nomorRekening, String namaPemilik, double saldo, String pin, double limitTarik) {
        super(nomorRekening, namaPemilik, pin, saldo);
        this.limitTarik = limitTarik;
    }

    @Override
    public void tarik(double jumlah) {
        if (jumlah > 0) {
            if (jumlah <= limitTarik && saldo >= jumlah) {
                saldo -= jumlah;
                System.out.println("Tarik tunai giro berhasil! Sisa saldo: Rp " + saldo);
            } else {
                System.out.println("Gagal! Melebihi limit tarik atau saldo tidak cukup.");
            }
        } else {
            System.out.println("Nominal penarikan tidak boleh negatif atau nol!");
        }
    }

    public double getLimitTarik() {
        return limitTarik;
    }
}
