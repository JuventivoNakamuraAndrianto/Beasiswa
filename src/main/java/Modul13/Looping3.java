/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;

/**
 *
 * @author JUVE
 */
public class Looping3 {
    public static void main(String[] args) {
        int jumblah = 0, bilangan = 110;
         do {
             jumblah = jumblah + bilangan;
             bilangan = bilangan + 5;
          } while (bilangan <= 100);
              System.out.println("Jumblah dari 5+10+...+100=  "+jumblah);
        
        
   
    }      
}
