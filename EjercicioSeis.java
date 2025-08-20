/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicioseis;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EjercicioSeis {

    public static void main(String[] args) {

       
        HashMap<String, String> usuarios = new HashMap<>();
        usuarios.put("admin", "1234");
        usuarios.put("pablo", "abcd");
        usuarios.put("maria", "5678");

        Scanner sc = new Scanner(System.in);
        boolean accesoConcedido = false;
        int intentos = 0;

        
        while (intentos < 3 && !accesoConcedido) {
            System.out.print("Introduce tu usuario: ");
            String usuario = sc.nextLine();
            System.out.print("Introduce tu contraseña: ");
            String contraseña = sc.nextLine();

            
            if (usuarios.containsKey(usuario) && usuarios.get(usuario).equals(contraseña)) {
                System.out.println("\n¡Ha accedido al area restringida!");
                accesoConcedido = true;
            } else {
                intentos++;
                if (intentos < 3) {
                    System.out.println("Usuario o contraseña incorrectos. Te quedan " + (3 - intentos) + " intentos.\n");
                } else {
                    System.out.println("\nLo siento no tiene acceso al area restringida.");
                }
            }
        }

        sc.close();
    }
}