/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5.Tugas;

/**
 *
 * @author hi
 */
public class NasabahIn {
    private String nama;
    
    private RekeningIN[] daftarRekening;
    private int jumlahRekening = 0;

    public NasabahIn(String nama, int kapasitas) {
        this.nama = nama;
        this.daftarRekening = new RekeningIN[kapasitas];
    }

    public void tambahRekening(RekeningIN rek) {
        if (jumlahRekening < daftarRekening.length) {
            daftarRekening[jumlahRekening] = rek;
            jumlahRekening++;
        }
    }

    public String getNama() {
        return nama;
    }

    // Method penting: Mencari rekening berdasarkan nomor rekening milik nasabah ini
    public RekeningIN cariRekeningByNomor(String noRek) {
        for (int i = 0; i < jumlahRekening; i++) {
            if (daftarRekening[i].getNomorRekening().equalsIgnoreCase(noRek)) {
                return daftarRekening[i];
            }
        }
        return null;
    }
}
