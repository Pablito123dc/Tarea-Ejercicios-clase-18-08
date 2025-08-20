/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciouno;

/**
 *
 * @author Pablo Alexander
 */
import java.util.ArrayList;
public class EjercicioUno {

   
    public static void main(String[] args) {
       
        ArrayList <Compañero> compañeros = new ArrayList <Compañero>();
        
       
        compañeros.add(new Compañero("John Cena"));
        compañeros.add(new Compañero("Batista"));
        compañeros.add(new Compañero("Josefina"));
        compañeros.add(new Compañero("Iniesta"));
        compañeros.add(new Compañero("Pedro"));
        compañeros.add(new Compañero("Messi"));
        
       
        System.out.println("Lista de companieros \n");
        for (Compañero c : compañeros) {
            System.out.println(c.getNombre());
        }
    }
}