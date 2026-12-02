/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */

public class rataRata { // Awal dari kelas rataRata
    public static void main(String[] args) {
        
        int bilangan, rataRata, data; /* Deklarasi variabel bilangan, rataRata, 
        dan data bertipe integer */
          

        int jumlah = 0, ulang = 1; // Deklarasi variabel jumlah bernilai 0 dan ulang bernilai 1

        Scanner A = new Scanner(System.in); // Scanner nerima input dari keyboard

        System.out.print("banyak data yang dimasukan :"); /* Tampilin pesan banyak data yang 
        dimasukkan */
        data = A.nextInt(); // Simpan banyak data di variabel data
        

        while (ulang <= 3) { /* Perulangan berjalan selama nilai ulang kurang dari 
              atau sama dengan 3 */

            System.out.print("Masukan data ke " + ulang + ":"); // Tampilin pesan masukan data ke :
            bilangan = A.nextInt(); // Simpan masukan data ke variabel bilangan
            

            jumlah = jumlah + bilangan; // Menambah bilangan ke variabel jumlah

            ulang++; // Menambah nilai ulang sebanyak 1
        }

        rataRata = jumlah / data; /* Menghitung rata-rata dengan membagi jumlah data 
        dengan banyak data */

        System.out.println("Rata-rata data adalah ="+rataRata); // Tampilkan hasil rata-rata data
    }
}
