/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject6;

/**
 *
 * @author Usuario
 */
public class Mavenproject6 {

    public static void main(String[] args) {
//matriz declarada
         int[][] matriz = {
            {9, 3, 5},
            {7, 1, 8},
            {4, 6, 2}
        };
        System.out.println("Matriz original:");
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
        int filaAOrdenar = 0; // Ordenar la segunda fila (índice 1)
        // Ordenar la fila especificada usando Bubble Sort
        int n = matriz[filaAOrdenar].length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (matriz[filaAOrdenar][j] > matriz[filaAOrdenar][j + 1]) {
                    int temp = matriz[filaAOrdenar][j];
                    matriz[filaAOrdenar][j] = matriz[filaAOrdenar][j + 1];
                    matriz[filaAOrdenar][j + 1] = temp;
 }
            }
        }
        System.out.println("\nMatriz después de ordenar la fila " + filaAOrdenar + ":");
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}

