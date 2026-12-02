/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package IfBelajar4;

/**
 *
 * @author JUVE
 */
public class LatihanFor {
    public static void main(String[] args) {
        for (int index = 1; index < 100; index *= 2) {
            System.out.println(index);
            
            int x = 0;
            for (int i = 0; i < 20; i++) {
                if (i % 2 == 0) {
                    x += i;
                }
                if (i % 3 == 0) {
                    x = 2 * i;
                }
                if (i % 5 == 0) {
                    x -= i;
                }    
                
                    
            }
        }
    }
    
}
