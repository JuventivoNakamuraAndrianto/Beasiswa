/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
import java.util.Scanner;
/**
 *
 * @author JUVE
 */
public class nilaiData { // Awal dari kelas nilaiData
    public static void main(String[] args) {

        double nilai,total; // Deklarasi variabel nilai,total bertipe double
        double jumlahKuadrat = 0,jumlahAkar = 0,jumlahData = 0; /* Deklarasi variabel jumlahKuadrat,
        jumlahAkar, dan jumlahData masing-masing bernilai 0 bertipe double */

        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.print("Masukan total nilai yang akan dimasukkan :"); /* Tampilkan pesan jumlah 
        nilai yang akan dimasukkan */
        total = input.nextDouble(); // Simpan input jumlah nilai ke dalam variabel total

        for(int i = 1; i <= total; i++) { // Ulang selama nilai i belum lebih dari total
            System.out.print("Masukan nilai ke"+i+":"); // Tampilkan pesan masukan nilai ke:
            nilai = input.nextDouble(); // Menyimpan input ke dalam variabel nilai

            if(nilai >= 1) { // Jika nilai yang dimasukkan lebih dari atau sama dengan 1
                jumlahKuadrat = jumlahKuadrat + (nilai * nilai); /* Menambahkan hasil kuadrat nilai
                ke dalam jumlahKuadrat */
                jumlahAkar = jumlahAkar + Math.sqrt(nilai); /* Menambahkan hasil akar nilai 
                ke dalam jumlahAkar */
                jumlahData = jumlahData + 1 / nilai; /* Menambahkan hasil 1 dibagi nilai 
                ke dalam jumlahData */
            }
       }
          System.out.println("Jumlah kuadrat data :"+jumlahKuadrat); /* Tampilkan pesan Jumlah 
          kuadrat data: */
          System.out.println("Jumlah akar data :"+jumlahAkar); // Tampilkan pesan Jumlah akar data:
          System.out.println("Jumlah 1/data :"+jumlahData); // Tampilkan pesan jumlah 1/data:
    }
}