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
public class KonversiSuhu2 { // Awal dari kelas KonversiSuhu2
    public static void main(String [] args) {
        int celcius, reamur, fahrenheit; /* Deklarasi variabel celcius,
        reamur, dan fahrenheit bertipe integer */

        int ulang = 1; // nilai awal perulangan

        Scanner A = new Scanner(System.in); // Scanner nerima input dari keyboard

        while(ulang <= 10) { // Cek nilai ulang, kurang dari sama dengan 10
            System.out.print("Masukan celcius ke" +ulang+ ":"); /* Tampilin pesan
            masukan celcius ke: */
            celcius = A.nextInt(); // Simpan nilai celcius ke dalam variabel celcius

            reamur = (4 * celcius) / 5; // Rumus konversi celcius ke reamur
            fahrenheit = (9 * celcius) / 5 + 32; // Rumus konversi celcius ke fahrenheit

            System.out.println("Konversi reamur :"+reamur); // Tampilin hasil konversi reamur
            System.out.println("Konversi fahrenheit :"+fahrenheit); /* Tampilin hasil konversi 
            fahrenheit */

            ulang++; // Menambah nilai ulang 
        }
    }
}