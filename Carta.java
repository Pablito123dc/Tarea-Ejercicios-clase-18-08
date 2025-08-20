/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicioocho;

/**
 *
 * @author Pablo Alexander
 */
class Carta {
    private int numero;
    private String palo;

    public Carta(int numero, String palo) {
        this.numero = numero;
        this.palo = palo;
    }

    public int getNumero() { return numero; }
    public String getPalo() { return palo; }

    @Override
    public String toString() {
        return numero + " de " + palo;
    }

 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Carta)) return false;
        Carta otra = (Carta) obj;
        return this.numero == otra.numero && this.palo.equals(otra.palo);
    }

    @Override
    public int hashCode() {
        return numero * 31 + palo.hashCode();
    }
}