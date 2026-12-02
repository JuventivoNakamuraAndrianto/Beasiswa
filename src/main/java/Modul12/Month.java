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
public class Month { // Awal dari kelas month
   public static void main(String [] args){
     String bulan; // Deklarasi variabel bulan bertipe string
     int jumblahHari = 0; // Deklarasi jumblahHari bertipe integer
     
     Scanner month = new Scanner(System.in); // Scanner nerima input dari keyboard
     System.out.print("masukan bulan berapa : "); // Tampilin pesan masukan bulan berapa
     bulan = month.next(); // simpan bulan di vatriabel bulan
     
     switch (bulan) { // Meriksa bulan untuk nentuin jumblah hari nya
         case "januari": jumblahHari = 31; // Jika bulan Januari, jumlah hari adalah 31
               break; // Menghentikan proses pada case
         case "februari": jumblahHari = 28; // Jika bulan Februari, jumlah hari adalah 28
               break; // Menghentikan proses pada case 
         case "maret": jumblahHari = 31; // Jika bulan Maret, jumlah hari adalah 31
               break; // Menghentikan proses pada case 
         case "april": jumblahHari = 30; // Jika bulan April, jumlah hari adalah 30
               break; // Menghentikan proses pada case 
         case "mei": jumblahHari = 31; // Jika bulan Mei, jumlah hari adalah 31
               break; // Menghentikan proses pada case 
         case "juni": jumblahHari = 30; // Jika bulan Juni, jumlah hari adalah 30
               break; // Menghentikan proses pada case 
         case "juli": jumblahHari = 31; // Jika bulan Juli, jumlah hari adalah 31
               break; // Menghentikan proses pada case 
         case "agustus": jumblahHari = 31; // Jika bulan Agustus, jumlah hari adalah 31
               break; // Menghentikan proses pada case 
         case "september": jumblahHari = 30; // Jika bulan September, jumlah hari adalah 30
               break; // Menghentikan proses pada case 
         case "oktober": jumblahHari = 31; // Jika bulan Oktober, jumlah hari adalah 31
               break; // Menghentikan proses pada case 
         case "november": jumblahHari = 30; // Jika bulan November, jumlah hari adalah 30
               break; // Menghentikan proses pada case 
         case "desember": jumblahHari = 31; // Jika bulan Desember, jumlah hari adalah 31
               break; // Menghentikan proses pada case 
         default: System.out.println("bulan tidak cocok"); // Tampilin pesan bulan tidak cocok
               break; // Menghentikan proses pada default
     }
       System.out.println("jumblah hari = "+jumblahHari); /* Tampilin jumblah hari dari bulan
       yang dimasukan
       */
   }
}