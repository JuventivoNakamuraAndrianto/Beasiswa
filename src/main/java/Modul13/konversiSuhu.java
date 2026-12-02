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
public class konversiSuhu { // Awal dari kelas konversiSuhu
    public static void main(String[] args) {
        int minimum, maximum, selisih; /* Deklarasi variabel minimum,
        maximum, dan selisih bertipe integer */

        int celcius, reamur, fahrenheit; /* Deklarasi variabel celcius,
        reamur, dan fahrenheit bertipe integer */

        Scanner A = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan nilai suhu minimum :"); /* Tampilin pesan masukan 
        nilai suhu minimum */
        minimum = A.nextInt(); // Simpan suhu minimum ke dalam variabel minimum

        Scanner B = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan nilai suhu maximum :"); /*  Tampilin pesan masukan 
        nilai suhu maximum */
        maximum = B.nextInt(); // Simpan suhu maximum ke dalam variabel maximum

        Scanner C = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan selisih kenaikan :"); // Tampilin pesan masukan selisih kenaikan
        selisih = C.nextInt(); // Simpan selisih kenaikan ke dalam variabel selisih
        
        celcius = minimum; // Masukan nilai minimum ke dalam variabel celcius
        System.out.println("Celcius    Reamur    Fahrenheit"); // Tampilin judul tabel

        

        while (celcius <= maximum) { // Cek suhu celcius, kurang dari sama dengan suhu maximum
            reamur = (4 * celcius) / 5; // Rumus konversi celcius ke reamur
            fahrenheit = (9 * celcius) / 5 + 32; // Rumus konversi celcius ke fahrenheit

            System.out.println(celcius + "          " + reamur + "          " + fahrenheit);
            // Tampilin hasil konversi suhu

            celcius = celcius + selisih;
            // Menambah nilai celcius sesuai selisih kenaikan
        }
        
    }
}