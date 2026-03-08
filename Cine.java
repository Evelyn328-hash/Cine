/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.matrizcine;

/**
 *
 * @author paus7
 */
import java.util.Scanner;
public class Cine {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[][] asientos = new int [3][4];
        System.out.print("Ingrese fila (0 a 2):");
        Scanner scanner = new Scanner (System.in);
        int f = scanner.nextInt();
        System.out.print("Ingrese columna (0 a 3):");
        int c = scanner.nextInt();
        asientos[f][c] = 1;
        System.out.println("Estado de la sala:");
        for(int i = 0; i <= 2; i++){
            for(int j = 0; j <= 3; j++){
                System.out.print(asientos[i][j]);
            }
            System.out.println();
        }
        scanner.close();
    }  
}
