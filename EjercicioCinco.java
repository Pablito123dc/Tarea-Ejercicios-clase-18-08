/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejerciciocinco;

import java.util.ArrayList;

/**
 * Ejemplo de colección de discos usando ArrayList
 */
public class EjercicioCinco{

    public static void main(String[] args) {

        
        ArrayList<Disco> discos = new ArrayList<>();

        // Agregamos algunos discos
        discos.add(new Disco("Thriller", "Michael Jackson", 1982));
        discos.add(new Disco("Back in Black", "AC/DC", 1980));
        discos.add(new Disco("The Dark Side of the Moon", "Pink Floyd", 1973));
        discos.add(new Disco("Rumours", "Fleetwood Mac", 1977));
        discos.add(new Disco("Hotel California", "Eagles", 1976));

       
        System.out.println(" Coleccion de Discos\n");
        for (Disco d : discos) {
            System.out.println(d + "\n");
        }
    }
}


class Disco {
    private String titulo;
    private String artista;
    private int año;

    public Disco(String titulo, String artista, int año) {
        this.titulo = titulo;
        this.artista = artista;
        this.año = año;
    }

    @Override
    public String toString() {
        return "Titulo: " + titulo +
               "\nArtista: " + artista +
               "\nAnio: " + año;
    }
}