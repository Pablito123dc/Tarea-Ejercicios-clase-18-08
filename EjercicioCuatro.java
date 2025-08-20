/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciocuatro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class EjercicioCuatro {

    public static void main(String[] args) {
      
        ArrayList<String> palabras = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("ORDENAR 10 PALABRAS POR TECLADO");
        System.out.println("Por favor  introduce 10 palabras vamos a ordenarlas:");

  
        for (int i = 0; i < 10; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            String palabra = sc.nextLine();
            palabras.add(palabra);
        }

      
        Collections.sort(palabras);

        
        System.out.println("\n PALABRAS ORDENADAS");
        for (String palabra : palabras) {
            System.out.println(palabra);
        }

        sc.close();
    }
}