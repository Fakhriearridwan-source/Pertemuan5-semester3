/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5.Tugas;

/**
 *
 * @author hi
 */
public class MainInheritance {
    public static void main(String[] args) {
          // 1. Buat Nasabah Budi (PIN: "1234")
        NasabahIn budi = new NasabahIn("Budi" , 2);
        RekTabungan tabunganBudi = new RekTabungan("001", "Budi", "1234", 50000, 2.5);
        RekGiro giroBudi = new RekGiro("0001", "Budi", 1300000,"1345", 5000000);
        budi.tambahRekening(tabunganBudi);
        budi.tambahRekening(giroBudi);
        
        // 2. Buat Nasabah Sari (PIN: "5567")
        NasabahIn sari = new NasabahIn("Sari", 2);
        RekGiro giroSari = new RekGiro("002", "Sari", 2000000, "5567", 5000000);
        sari.tambahRekening(giroSari);

        // 3. Masukkan nasabah ke database ATM
        NasabahIn[] databaseBank = new NasabahIn[2];
        databaseBank[0] = budi;
        databaseBank[1] = sari;

        // 4. Jalankan mesin ATM
        ATMIn mesinAtm = new ATMIn(databaseBank);
        mesinAtm.mulai();
    }
}
