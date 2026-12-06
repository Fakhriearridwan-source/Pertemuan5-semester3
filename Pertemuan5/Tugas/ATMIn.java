/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan5.Tugas;

import java.util.Scanner;

/**
 *
 * @author hi
 */
public class ATMIn {
    private NasabahIn[] databaseNasabah;

    public ATMIn(NasabahIn[] databaseNasabah) {
        this.databaseNasabah = databaseNasabah;
    }

    public void mulai() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SELAMAT DATANG DI MESIN ATM ===");
        
        // 1. Meminta input Nomor Rekening
        System.out.print("Masukkan Nomor Rekening Anda: ");
        String inputNoRek = scanner.nextLine();

        //RekeningIN rekAktif = null;
        RekeningIN rekeningTerkait = null;

        // Mencari rekening yang cocok di seluruh database nasabah
        for (int i = 0; i < databaseNasabah.length; i++) {
            RekeningIN rek = databaseNasabah[i].cariRekeningByNomor(inputNoRek);
            if (rek != null) {
                rekeningTerkait = rek;
                break;
            }
        }

        if (rekeningTerkait == null) {
            System.out.println("Maaf, Nomor Rekening '" + inputNoRek + "' tidak ditemukan di sistem!");
            return;
        }

        System.out.println("-> Rekening ditemukan! Pemilik: " + rekeningTerkait.getNamaPemilik());

        // 2. Verifikasi PIN (Maksimal 3 kali kesempatan)
        int kesempatan = 3;
        boolean isLogin = false;

        while (kesempatan > 0) {
            System.out.print("Masukkan PIN Anda: ");
            String inputPin = scanner.nextLine();

            if (rekeningTerkait.verifikasiPin(inputPin)) {
                System.out.println("Login Berhasil! Halo, " + rekeningTerkait.getNamaPemilik());
                isLogin = true;
                break;
            } else {
                kesempatan--;
                System.out.println("PIN Salah! Sisa kesempatan: " + kesempatan);
                if (kesempatan == 0) {
                    System.out.println("\n[PERINGATAN] PIN salah 3 kali. Kartu Anda diblokir!");
                    System.exit(0);
                }
            }
        }

        // 3. Masuk ke Menu Utama ATM
        if (isLogin) {
            int pilihan = 0;
            do {
                System.out.println("\n===========================");
                System.out.println("       MENU UTAMA ATM      ");
                System.out.println("    No. Rek: " + rekeningTerkait.getNomorRekening());
                System.out.println("===========================");
                System.out.println("1. Cek Saldo");
                System.out.println("2. Tarik Tunai");
                System.out.println("3. Setor Tunai");
                System.out.println("4. Info Detail Rekening");
                System.out.println("5. Keluar");
                System.out.print("Pilih menu (1-5): ");
                pilihan = scanner.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.println("Saldo Anda saat ini: Rp " + rekeningTerkait.getSaldo());
                        break;
                    case 2:
                        System.out.print("Masukkan jumlah penarikan: Rp ");
                        double jumlahTarik = scanner.nextDouble();
                        rekeningTerkait.tarik(jumlahTarik);
                        break;
                    case 3:
                        System.out.print("Masukkan jumlah setor: Rp ");
                        double jumlahSetor = scanner.nextDouble();
                        rekeningTerkait.setor(jumlahSetor);
                        break;
                    case 4:
                        // Mengecek apakah rekening ini Tabungan atau Giro menggunakan 'instanceof'
                        if (rekeningTerkait instanceof RekTabungan) {
                            RekTabungan rt = (RekTabungan) rekeningTerkait;
                            System.out.println("\n--- INFO REKENING TABUNGAN ---");
                            System.out.println("No. Rekening : " + rt.getNomorRekening());
                            System.out.println("Nama Pemilik : " + rt.getNamaPemilik());
                            System.out.println("Saldo        : Rp " + rt.getSaldo());
                            System.out.println("Bunga        : " + rt.getBunga() + "%");
                            System.out.println("Estimasi Bunga: Rp " + rt.setBunga());
                        } else if (rekeningTerkait instanceof RekGiro) {
                            RekGiro rg = (RekGiro) rekeningTerkait;
                            System.out.println("\n--- INFO REKENING GIRO ---");
                            System.out.println("No. Rekening : " + rg.getNomorRekening());
                            System.out.println("Nama Pemilik : " + rg.getNamaPemilik());
                            System.out.println("Saldo        : Rp " + rg.getSaldo());
                            System.out.println("Limit Tarik  : Rp " + rg.getLimitTarik());
                        }
                        break;
                    case 5:
                        System.out.println("Terima kasih telah menggunakan ATM ini.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } while (pilihan != 5);
        }
        scanner.close();
    }
}
