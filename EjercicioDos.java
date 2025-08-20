/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciodos;

import java.util.ArrayList;
import java.util.Random;

public class EjercicioDos {
    public static void main(String[] args) {
        
        
        Random random = new Random();
        
        
        int tamaño = random.nextInt(11) + 10; 
        
 
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        
  
        for (int i = 0; i < tamaño; i++) {
            numeros.add(random.nextInt(101)); 
        }
        
       
        System.out.println("=== Números generados ===");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
        System.out.println("\n");
        
 
        int suma = 0;
        int max = numeros.get(0);
        int min = numeros.get(0);
        
        for (int n : numeros) {
            suma += n;
            if (n > max) max = n;
            if (n < min) min = n;
        }
        
       
        double media = (double) suma / numeros.size();
        
 
        System.out.println("Resultados de los numeros");
        System.out.println("Tamanio de la lista: " + numeros.size());
        System.out.println("Suma de los numeros: " + suma);
        System.out.println("Media de los numeros: " + media);
        System.out.println("Maximo de los numeros: " + max);
        System.out.println("Minimo de los numeros: " + min);
    }
}