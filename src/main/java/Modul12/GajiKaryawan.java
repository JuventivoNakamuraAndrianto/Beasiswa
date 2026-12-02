/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class GajiKaryawan { // Awal dari kelas gaji karyawan
    public static void main(String[] args) { 

        int masaKerja, golongan; // Deklarasi variabel masa kerja dan golongan bertipe integer
        double gajiPokok, totalGaji, bonus = 0; /* Deklarasi variabel gaji pokok, total gaji, 
        dan bonus bertipe double */
        
        Scanner gaji = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan gaji pokok :"); // Tampilkan pesan masukan gaji pokok
        gajiPokok = gaji.nextDouble(); // Simpan gaji pokok di variabel gajiPokok

        Scanner group = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan golongan :"); // Tampilkan pesan masukan golongan
        golongan = group.nextInt(); // Simpan golongan di variabel golongan

        Scanner masa = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan masa kerja :"); // Tampilkan pesan masukan golongan
        masaKerja = masa.nextInt(); // Simpan masa kerja di variabel masaKerja


        switch (golongan) { // meriksa golongan karyawan, dan nentuin bonus sesuai masa kerja

            case 1: // Jika golongan karyawan 1
                if (masaKerja >= 0 && masaKerja <= 10) { // Meriksa masa kerja 0 sampai 10 tahun
                    bonus = 0.5; // Menentukan bonus sebesar 50%
                }
                else if (masaKerja >= 11 && masaKerja <= 20) { /* Meriksa masa kerja 11 sampai 
                    20 tahun */
                    bonus = 0.6; // Menentukan bonus sebesar 60%
                }
                else if (masaKerja >= 21 && masaKerja <= 30) { /* Meriksa masa kerja 21 sampai 
                    30 tahun */
                    bonus = 0.7; // Menentukan bonus sebesar 70%
                }
                break; // Menghentikan proses pada case 

            case 2: // Jika golongan karyawan 2
                if (masaKerja >= 0 && masaKerja <= 10) { // Meriksa masa kerja 0 sampai 10 tahun
                    bonus = 0.6; // Menentukan bonus sebesar 60%
                }
                else if (masaKerja >= 11 && masaKerja <= 20) { /* Meriksa masa kerja 11 sampai 
                    20 tahun */
                    bonus = 0.7; // Menentukan bonus sebesar 70%
                }
                else if (masaKerja >= 21 && masaKerja <= 30) { /* Meriksa masa kerja 21 sampai 
                    30 tahun */
                    bonus = 0.8; // Menentukan bonus sebesar 80%
                }
                break; // Menghentikan proses pada case 

            case 3: // Jika golongan karyawan 3
                if (masaKerja >= 0 && masaKerja <= 10) { // Meriksa masa kerja 0 sampai 10 tahun
                    bonus = 0.7; // Menentukan bonus sebesar 70%
                }
                else if (masaKerja >= 11 && masaKerja <= 20) { /* Meriksa masa kerja 11 sampai 
                    20 tahun */
                    bonus = 0.8; // Menentukan bonus sebesar 80%
                }
                else if (masaKerja >= 21 && masaKerja <= 30) { /* Meriksa masa kerja 21 sampai 
                    30 tahun */
                    bonus = 0.9; // Menentukan bonus sebesar 90%
                }
                break; // Menghentikan proses pada case

            case 4: // Jika golongan karyawan 4
                if (masaKerja >= 0 && masaKerja <= 10) { /* Meriksa masa kerja 0 sampai 
                    10 tahun */
                    bonus = 0.8; // Menentukan bonus sebesar 80%
                }
                else if (masaKerja >= 11 && masaKerja <= 20) { /* Meriksa masa kerja 11 sampai 
                    20 tahun */
                    bonus = 0.9; // Menentukan bonus sebesar 90%
                }
                else if (masaKerja >= 21 && masaKerja <= 30) { /* Meriksa masa kerja 21 sampai 
                    30 tahun */
                    bonus = 1.0; // Menentukan bonus sebesar 100%
                }
                break; // Menghentikan proses pada case
        }

        totalGaji = gajiPokok + (bonus * gajiPokok); /* Menghitung total gaji setelah 
        ditambah bonus */

        System.out.printf("Total gaji pokok setelah ditambah bonus adalah:" + totalGaji); 
        /* Cetak total gaji */
    }
}