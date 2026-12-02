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
public class kaos { // Awal dari kelas kaos
    public static void main(String[] args) { 
        String ukuranKaos; // Deklarasi variabel ukuran kaos bertipe String
        int jumblahKaos; // Deklarasi variabel jumlah kaos bertipe integer
        int hargaKaos = 0; // Deklarasi variabel harga kaos bertipe integer dengan nilai awal 0
        int total; // Deklarasi variabel total bertipe integer

        Scanner size = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("masukan ukuran kaos :"); // Tampilin pesan masukkan ukuran kaos
        ukuranKaos = size.next(); // Simpan ukuran kaos di variabel ukuranKaos

        Scanner amount = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("masukan jumblah kaos :"); // Tampilin pesan masukkan jumblah kaos
        jumblahKaos = amount.nextInt(); // Simpan jumlah kaos di variabel jumblahKaos

        switch (ukuranKaos) { // Meriksa ukuran kaos untuk nentuin harga yang sesuai
           case "S": hargaKaos = 30000; // Jika ukuran S, harga kaos adalah 30000
           break; // Menghentikan proses pada case
           case "M": hargaKaos = 38000; // Jika ukuran M, harga kaos adalah 38000
           break; // Menghentikan proses pada case
           case "L": hargaKaos = 45000; // Jika ukuran L, harga kaos adalah 45000
           break; // Menghentikan proses pada case
           case "XL": hargaKaos = 50000; // Jika ukuran XL, harga kaos adalah 50000
           break; // Menghentikan proses pada case
           case "XXL": hargaKaos = 60000; // Jika ukuran XXL, harga kaos adalah 60000
           break; // Menghentikan proses pada case
           default: System.out.println("ukuran tidak cocok"); // Tampilin pesan ukuran tidak cocok
           break; // Menghentikan proses pada default
        }
        
        total = jumblahKaos * hargaKaos; /*  Menghitung total harga dengan cara 
        jumlah kaos dikali harga kaos
        */

        System.out.print("total harganya adalah=  " + total); // Menampilkan total harga kaos
    } 
} 