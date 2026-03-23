/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana14;
import java.util.Scanner;
/**
 *
 * @author USER_LENOVO
 */
public class TareaSemana14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner cs = new Scanner (System.in);
        System.out.print("Ingrese la primera nota: ");
        double n1 = cs.nextDouble();
        
        System.out.print("Ingrese la segunda nota: ");
        double n2 = cs.nextDouble();
        
        System.out.print("Ingrese la tercera nota: ");
        double n3 = cs.nextDouble();
        // Llamada a la funcion
        double resultado = calcularPromedio(n1, n2, n3);
        
        // Mostar resultado
        System.out.println("El promedio es: " + resultado);
        
    }
private static double calcularPromedio(double n1, double n2, double n3) {
        return (n1+ n2+ n3)/3;
}
}

