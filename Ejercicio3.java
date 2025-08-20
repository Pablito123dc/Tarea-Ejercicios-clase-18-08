/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;


public class Ejercicio3 {

    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("ORDENAR 10 NUMEROS INTRODUCIDOS POR TECLADO");
        System.out.println("Por favor, introduce 10 numeros enteros:");

      
        for (int i = 0; i < 10; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            int num = sc.nextInt();
            numeros.add(num);
        }

     
        Collections.sort(numeros);

     
        System.out.println("\nNUMEROS ORDENADOS");
        for (int num : numeros) {
            System.out.println(num);
        }

        sc.close();
    }
}