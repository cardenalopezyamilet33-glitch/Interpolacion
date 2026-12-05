/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interpolacion;

/**
 *
 * @author Carde
 */
public class Main {
       public static void main(String[] args) {
        // Nodos de prueba
        double[] x = {1, 2, 4, 5};
        double[] y = {2, 3, 7, 4};
        double xEval = 3.0;

        System.out.println("=== INTERPOLACION: LAGRANGE vs NEWTON ===");
        System.out.println("Nodos x: {1, 2, 4, 5}");
        System.out.println("Nodos y: {2, 3, 7, 4}");
        System.out.println("Punto a evaluar: x = " + xEval);
        System.out.println();

        System.out.println("--- Metodo de Lagrange ---");
        double resLagrange = interpolacionLagrange.interpolacionLagrange(x, y, xEval);
        System.out.printf("P(%.2f) = %.6f%n%n", xEval, resLagrange);

        System.out.println("--- Metodo de Diferencias Divididas de Newton ---");
        double resNewton = InterpolacionNewton.interpolacionNewton(x, y, xEval);
        System.out.printf("P(%.2f) = %.6f%n%n", xEval, resNewton);

        System.out.printf("Diferencia entre metodos: %.10f%n", Math.abs(resLagrange - resNewton));
    }
}
