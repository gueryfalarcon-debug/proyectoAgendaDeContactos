/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseNodo;

import ClaseContacto.Contacto;

/**
 *
 * @author guery
 */
public class ClaseNodoBinario {

    Contacto dato;
    ClaseNodoBinario hijoIzquierdo;
    ClaseNodoBinario hijoDerecho;

    public ClaseNodoBinario(Contacto dato) {
        this.dato = dato;
        this.hijoIzquierdo = null;
        this.hijoDerecho = null;
    }

    public Contacto getDato() {
        return dato;
    }

    public void setDato(Contacto dato) {
        this.dato = dato;
    }

    public ClaseNodoBinario getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public void setHijoIzquierdo(ClaseNodoBinario hijoIzquierdo) {
        this.hijoIzquierdo = hijoIzquierdo;
    }

    public ClaseNodoBinario getHijoDerecho() {
        return hijoDerecho;
    }

    public void setHijoDerecho(ClaseNodoBinario hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    public static boolean esNodoVacio(ClaseNodoBinario nodo) {
        return nodo == null;
    }

    public static boolean esNodoHoja(ClaseNodoBinario nodo) {
        return nodo != null && nodo.getHijoDerecho() == null && nodo.getHijoIzquierdo() == null;
    }

}
