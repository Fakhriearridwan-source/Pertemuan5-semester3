/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5.Tugas;

/**
 *
 * @author hi
 */
public class RekeningIN {
    protected String nomorRekening;
    protected String namaPemilik;
    protected String Pin;
    protected double saldo;

    public RekeningIN(String nomorRekening, String namaPemilik, String pin, double saldo) {
        this.nomorRekening = nomorRekening;
        this.namaPemilik = namaPemilik;
        this.Pin=pin;
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
        }
    }
    
    public void setpin(String pin){
        if (pin == null || pin.trim().isEmpty()){
            System.out.println("PIN tidak boleh kosong!");
        }else{
            this.Pin=pin;
        }
    }
    
    public void setor(double jumlah) {
        if (jumlah >= 10000) {
            saldo += jumlah;
            System.out.println("Setor tunai berhasil! Saldo sekarang: Rp " + saldo);
        } else {
            System.out.println("Nominal setor kurang dari Rp10000!");
        }
    }

    public void tarik(double jumlah) {
        if (jumlah > 50000) {
            if (saldo >= jumlah) {
                saldo -= jumlah;
                System.out.println("Tarik tunai berhasil! Sisa saldo: Rp " + saldo);
            } else {
                System.out.println("Gagal! Saldo tidak mencukupi.");
                System.out.println("Saldo tidak boleh kurang dari Rp50000");
            }
        } else {
            System.out.println("Saldo anda tersisa Rp50000!!");
            System.out.println("Saldo tidak boleh kurang dari Rp50000");
        }
    }
    
    public void setnomorRekening(String noRek){
        if (noRek == null || noRek.trim().isEmpty()){
            System.out.println("Nomor Rekening tidak boleh kosong!");
        }else{
            this.nomorRekening=noRek;
        }
    }
    public void setsaldo(double saldo){
        if(saldo < 50000){
            System.out.println("Saldo tidak boleh Kurang dari Rp50000!");
        }else {
            this.saldo=saldo;
        }
    }
    public double getSaldo() {
        return saldo;
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }
    
     public boolean verifikasiPin(String inputPin) {
        return this.Pin.equals(inputPin);
    }
}
