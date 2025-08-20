/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciosiete;

import java.util.ArrayList;
import java.util.Random;

 public class EjercicioSiete {
 
public static void main(String[] args) {
        Random random = new Random();
        ArrayList<Moneda> listaMonedas = new ArrayList<>();
        int[] valores = {1, 2, 5, 10, 25, 50, 100, 200};
        String[] posiciones = {"cara", "cruz"};

        for (int i = 0; i < 6; i++) {
            int valor = valores[random.nextInt(valores.length)];
            String posicion = posiciones[random.nextInt(posiciones.length)];

          
            listaMonedas.add(new Moneda(valor, posicion));
        }

        System.out.println("Secuencia de monedas");
        for (Moneda m : listaMonedas) {
            System.out.println(m);
        }
    }
 }