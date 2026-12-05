/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpolacion;

/**
 *
 * @author Carde
 */
public class InterpolacionNewton {
    

    public static double interpolacionNewton(double[] x, double[] y, double xEval) {
        int n = x.length;
        double[][] tabla = new double[n][n];

        // Primera columna: valores de y
        for (int i = 0; i < n; i++) {
            tabla[i][0] = y[i];
        }

        // Diferencias divididas
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < n - j; i++) {
                tabla[i][j] = (tabla[i + 1][j - 1] - tabla[i][j - 1]) / (x[i + j] - x[i]);
            }
        }

        // Imprimir matriz de diferencias divididas
        System.out.println("Matriz de diferencias divididas:");
        System.out.printf("%-8s", "x");
        for (int j = 0; j < n; j++) {
            System.out.printf("%-12s", "Orden " + j);
        }
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8.2f", x[i]);
            for (int j = 0; j < n - i; j++) {
                System.out.printf("%-12.4f", tabla[i][j]);
            }
            System.out.println();
        }

        // Evaluar polinomio de Newton
        double resultado = tabla[0][0];
        double producto = 1.0;
        for (int j = 1; j < n; j++) {
            producto *= (xEval - x[j - 1]);
            resultado += tabla[0][j] * producto;
        }
        return resultado;
    }
}
