/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;
/**
 *
 * @author JUVE
 */

public class bensin { // Awal dari kelas bensin
    public static void main(String[] args) {
        int harga = 6500; // Deklarasi variabel harga bernilai 6500, bertipe integer
        int jumlah = 1;   // Deklarasi variabel jumlah bernilai 1, bertipe integer

        while (jumlah <= 20) { // Perulangan berjalan selama jumlah kurang dari atau sama dengan 20
            System.out.println(jumlah + "     " + harga);
            // Tampilkan jumlah liter dan harga bensin 

            jumlah = jumlah + 1;
            // Tambah jumlah liter sebanyak 1 setiap perulangan

            harga = harga + 6500;
            // Tambah harga bensin 6500 setiap perulangan
        }
        
    }
    
}

