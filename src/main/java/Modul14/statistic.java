/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class statistic { // Awal dari kelas statistic
    public static void main(String[] args) { 

        int bilangan,rentangData; // Deklarasi variabel bilangan dan rentangData bertipe integer
        int ulang = 1,jumlahKuadrat = 0,maksimum=0,minimum=0; /* Deklarasi variabel ulang bernilai 1,
        jumlahKuadrat bernilai 0,maksimum,dan minimum masing masing bernilai o bertipe integer
        */
        double jumlah = 0,data,rataRata,variansi,deviasiStandard; /* Deklarasi variabel jumblah
        bernilai 0,data,rataRata,variansi,DeviasiStandard bertipe double
        */

        Scanner A = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.print("banyak data yang dimasukan :"); /* Tampilkan pesan banyak data yang 
        dimasukkan */
        data = A.nextInt(); // Menyimpan input banyak data ke dalam variabel data

        while (ulang <= data) { // Ulangi selama nilai ulang belum lebih dari data

            System.out.print("Masukan data ke " + ulang + ":"); // Tampilkan pesan masukan data ke:
            bilangan = A.nextInt(); // Menyimpan input ke dalam variabel bilangan

            jumlah = jumlah + bilangan; // Jumlahkan semua bilangan yang dimasukkan
            jumlahKuadrat = jumlahKuadrat + (bilangan * bilangan); /* Menghitung jumlah kuadrat 
            dari setiap bilangan */

            if (ulang == 1) { // Jika data yang dimasukkan merupakan data pertama
                maksimum = bilangan; // Menetapkan bilangan pertama sebagai nilai maksimum
                minimum = bilangan; // Menetapkan bilangan pertama sebagai nilai minimum
            } else { 
                if (bilangan > maksimum) { // Jika bilangan lebih besar dari maksimum
                    maksimum = bilangan; // Mengganti nilai maksimum dengan bilangan tersebut
                }
                if (bilangan < minimum) { // Jika bilangan lebih kecil dari minimum
                    minimum = bilangan; // Mengganti nilai minimum dengan bilangan tersebut
                }
            }
            ulang++; // Menambah nilai ulang sebanyak 1
        }  

         rentangData = maksimum - minimum; // Hitung rentang data 
         rataRata = jumlah / data; // Hitung nilai rata-rata
         variansi = (jumlahKuadrat - data * rataRata * rataRata) / data; // hitung nilai variansi
         deviasiStandard = Math.sqrt(variansi); // Hitung nilai deviasi standard

          System.out.println("Data terbesar :"+maksimum); // Tampilkan data terbesar
          System.out.println("Data terkecil :"+minimum); // Tampilkan data terkecil
          System.out.println("Rentang data :"+rentangData); // Tampilkan rentang data
          System.out.println("Rata-rata :"+rataRata); // Tampilkan hasil rata-rata
          System.out.println("Variansi :"+variansi); // Tampilkan hasil variansi
          System.out.println("Deviasi standard :"+deviasiStandard); /* Tampilkan hasil deviasi 
          standard */
    }
}