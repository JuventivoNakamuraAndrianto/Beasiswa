/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul10;

/**
 *
 * @author JUVE
 */
public class SegiTigaSikuSiku { // Awal dari kelas segitiga siku siku
  public static void main(String[] args) {
      int alas, tinggi; // Deklarasi variabel alas dan tinggi bertipe integer
      double panjangSisiMiring; // Deklarasi variabel panjang sisi miring bertipe double
      
      alas = 8; // Masukan nilai alas
      tinggi = 10; // Masukan nilai tinggi
      panjangSisiMiring = Math.sqrt((alas * alas) + (tinggi * tinggi)); /* Rumus panjang sisi miring
      segitiga siku siku
      */
      
        System.out.println("panjangSisiMiring SegiTigaSikuSiku dengan alas :"+alas+" "
        + "dan tinggi:"+tinggi+" adalah ="+panjangSisiMiring);
        // Cetak hasil panjang sisi miring segitiga siku siku
      
    
 }
    
}
