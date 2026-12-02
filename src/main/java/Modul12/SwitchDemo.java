/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12;

/**
 *
 * @author JUVE
 */
public class SwitchDemo { // Awal dari kelas SwitchDemo
    public static void main(String[] args) { 
       int month = 8; // Deklarasi variabel month bernilai 8
       String monthString; // Deklarasi variabel monthString bertipe String

       switch (month) { // Meriksa nilai month untuk nentuin case yang sesuai
         case 1: monthString = "January"; // Jika month bernilai 1, bulan adalah January
                 break; // Menghentikan proses pada case
         case 2: monthString = " February "; // Jika month bernilai 2, bulan adalah February
                 break; // Menghentikan proses pada case
         case 3: monthString = " March "; // Jika month bernilai 3, bulan adalah March
                 break; // Menghentikan proses pada case
         case 4: monthString = " April "; // Jika month bernilai 4, bulan adalah April
                 break; // Menghentikan proses pada case
         case 5: monthString = " May "; // Jika month bernilai 5, bulan adalah May
                 break; // Menghentikan proses pada case
         case 6: monthString = " June "; // Jika month bernilai 6, bulan adalah June
                 break; // Menghentikan proses pada case
         case 7: monthString = " July "; // Jika month bernilai 7, bulan adalah July
                 break; // Menghentikan proses pada case
         case 8: monthString = " August "; // Jika month bernilai 8, bulan adalah August
                 break; // Menghentikan proses pada case
         case 9: monthString = " September "; // Jika month bernilai 9, bulan adalah September
                 break; // Menghentikan proses pada case
         case 10: monthString = " October "; // Jika month bernilai 10, bulan adalah October
                 break; // Menghentikan proses pada case
         case 11: monthString = " November "; // Jika month bernilai 11, bulan adalah November
                 break; // Menghentikan proses pada case
         case 12: monthString = " December "; // Jika month bernilai 12, bulan adalah December
                 break; // Menghentikan proses pada case
         default: monthString = "Invalid month"; // Jika nilai month gak sesuai
                 break; // Menghentikan proses pada case
       }

       System.out.println(monthString); // Tampilin pesan nama bulan
    }
}