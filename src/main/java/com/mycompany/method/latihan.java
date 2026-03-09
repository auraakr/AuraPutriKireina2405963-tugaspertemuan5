/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.method;

/**
 *
 * @author HP
 */
import java.util.Scanner;
public class latihan {
    static void cekBilangan(int a) {
        System.out.print("ganjil: ");
        for(int i=1; i <= a; i++) {
            if (i % 2 != 0) {
                System.out.print(i+" ");
            }
        }
        System.out.print("\ngenap: ");
        for(int i=1; i <= a; i++) {
            if (i % 2 == 0) {
                System.out.print(i+" ");
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int a = in.nextInt();
        
        cekBilangan(a);
    }
}
