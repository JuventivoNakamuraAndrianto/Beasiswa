/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IfBelajar4;

/**
 *
 * @author JUVE
 */
public class nestedForLoop {
    public static void main(String[] args) {
        int tinggi = 4;
        for(int i = 1; i <= tinggi; i++) {
            for (int j = 1; j <= tinggi - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2*i-1); j++) {
                System.out.print("* "); 
            }
            System.out.println();
        }
    }
    
}
