/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.busquedaarreglomultidimensional;

/**
 *
 * @author dcobo
 */
public class BusquedaArregloMultidimensional {

    public static void main(String[] args) {
        //matriz 3x3 
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int valorBuscado = 9;

        // búsqueda dentro de la matriz
        int filaEncontrada = -1;
        int columnaEncontrada = -1;

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == valorBuscado) {
                    filaEncontrada = fila+1;
                    columnaEncontrada = col+1;
                    break;  // Salir del ciclo interno
                }
            }
            if (filaEncontrada != -1) {
                break;  // Salir del ciclo externo 
            }
        }

        // 3. Imprimir resultado
        if (filaEncontrada == -1) {
            System.out.println("El valor " + valorBuscado + " no se encontro en la matriz.");
        } else {
            System.out.println("El valor " + valorBuscado + " se encontro en la posicion: [" 
                + filaEncontrada + ", " + columnaEncontrada + "]");
        }
    }
}
