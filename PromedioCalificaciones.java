/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package promediocalificacion;  // 

public class PromedioCalificaciones {

    // Método para calcular el promedio de dos notas
    public static double calcularPromedio(double nota1, double nota2) {
        return (nota1 + nota2) / 2;
    }

    // Método principal
    public static void main(String[] args) {
        double nota1 = 8.5;
        double nota2 = 9.0;

        double resultado = calcularPromedio(nota1, nota2);

        System.out.println("El promedio del estudiante es: " + resultado);
    }
}