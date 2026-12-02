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
public class resistor { // Awal dari kelas resistor
    public static void main(String[] args) {

        int nilai,total; // Deklarasi variabel nilai dan total bertipe integer
        double seri=0,pararel=0; /* Deklarasi variabel seri dan pararel masing-masing
        bernilai 0 bertipe double */
        String jenis; // Deklarasi variabel jenis bertipe String

        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.print("Masukan total resistor :"); // Tampilkan pesan masukan total resistor
        total = input.nextInt(); // Simpan jumlah resistor ke dalam variabel total

        System.out.print("Resistor disusun seri atau pararel :"); /* Tampilkan pesan 
        pilihan jenis rangkaian */
        jenis = input.next(); // Simpan pilihan rangkaian ke dalam variabel jenis

        for (int i = 1; i <= total; i++) { // Ulangi selama nilai i belum lebih dari total

            System.out.print("Masukan nilai resistor ke" +i+":"); /* Tampilkan pesan masukan nilai 
            resistor ke */
            nilai = input.nextInt(); // Simpan input nilai ke dalam variabel nilai

            switch(jenis) { // Tentukan perhitungan berdasarkan jenis rangkaian
                case"seri": seri = seri + nilai; /* Jumlahkan nilai resistor yang disusun 
                secara seri */
                break; // Hentikan proses pada case seri

                case"pararel": pararel = 1 / pararel + 1 / nilai; /* Jumlahkan nilai resistor yang 
                disusun secara pararel */
                break; // Hentikan proses pada case pararel
            }
        }

        switch(jenis) { // Tentukan hasil yang akan ditampilkan berdasarkan jenis rangkaian
            case"seri":
            System.out.print("jumblah resistor :"+seri); // Tampilkan hasil jumlah resistor seri
            break; // Hentikan proses pada case seri

            case"pararel":
            System.out.println("Jumblah resistor :"+pararel); /* Tampilkan hasil jumlah 
            resistor pararel */
        }
    }
}