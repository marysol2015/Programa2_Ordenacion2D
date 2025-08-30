/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenacion2d;

import java.util.Arrays;

public class Programa2_Ordenacion2D {
public static void main(String[] args) {
        int[][] matriz = {
            {2, 1, 14},
            {6, 3, 9},
            {4, 7, 8}
        };

        int filaAOrdenar = 1;

        System.out.println("Matriz original:");
        imprimirmatriz(matriz);

        ordenarFilaBubbleSort(matriz, filaAOrdenar);

        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada con Bubble Sort:");
        imprimirmatriz(matriz);
    }
    
    public static void ordenarFilaBubbleSort(int[][] matriz, int filaElige) {
        int[] fila = matriz[filaElige];
        int n = fila.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (fila[j] > fila[j + 1]) {
                    int temp = fila[j];
                    fila[j] = fila[j + 1];
                    fila[j + 1] = temp;
                }
            }
        }
    }
    
    public static void imprimirmatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }
}