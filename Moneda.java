/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosiete;

/**
 *
 * @author Pablo Alexander
 */
class Moneda {
    private int valor;     
    private String posicion; 

    public Moneda(int valor, String posicion) {
        this.valor = valor;
        this.posicion = posicion;
    }

    public int getValor() { return valor; }
    public String getPosicion() { return posicion; }

    @Override
    public String toString() {
        if (valor >= 100) {
            return (valor / 100) + " euro" + (valor / 100 > 1 ? "s" : "") + " - " + posicion;
        } else {
            return valor + " centimos - " + posicion;
        }
    }
}
