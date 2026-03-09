/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.method;

import java.util.Scanner;

/*
oleh: 2405963 Aura Putri Kireina
 */
public class soalTiga {
    static int nfaktor(int n) {
        if (n < 0) {
            System.out.println("n harus lebih dari 0");
            return 0;
        }
        
        int jumlah = 1;
        System.out.print(n+"!=");
        
        for (int i = n; i >= 1; i--) {
            if (i != 1) {
                System.out.print(i+"*");
            } else {
                System.out.print(i);
            }
            jumlah *= i;
        }
        return jumlah;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
        
        System.out.print("N=");
        int n = in.nextInt();
        
        System.out.println("="+nfaktor(n));
        
    }
}
