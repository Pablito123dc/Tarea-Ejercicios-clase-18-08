/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicioocho;

import java.util.ArrayList;
import java.util.Random;
public class EjercicioOcho {

     public static void main(String[] args) {
        Random random = new Random();
        ArrayList<Carta> baraja = new ArrayList<>();
        ArrayList<Carta> seleccionadas = new ArrayList<>();
        String[] palos = {"Oros", "Copas", "Espadas", "Bastos"};

       
        for (String palo : palos) {
            for (int num = 1; num <= 12; num++) {
                baraja.add(new Carta(num, palo));
            }
        }

        while (seleccionadas.size() < 10) {
            int indice = random.nextInt(baraja.size());
            Carta carta = baraja.get(indice);
            if (!seleccionadas.contains(carta)) {
                seleccionadas.add(carta);
            }
        }

        System.out.println("10 cartas aleatorias");
        for (Carta c : seleccionadas) {
            System.out.println(c);
        }
    }
}