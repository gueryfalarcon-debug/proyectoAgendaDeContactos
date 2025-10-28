/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ArbolDeContactos;

import ClaseNodo.ClaseNodoBinario;
import InterfaceArbolContactos.IArbolDeContactos;
import ClaseContacto.Contacto;
import Excepciones.ExcepcionDatoVacio;
import Excepciones.ExcepcionDatoNoExiste;

/**
 *
 * @author guery
 */
public class ArbolContactos implements IArbolDeContactos {

    private ClaseNodoBinario raiz;

    public boolean EsArbolVacio(ClaseNodoBinario nodo) {
        if (raiz.esNodoVacio(nodo)) {
            return true;
        }
        return false;
    }

    @Override
    public void insertarContacto(Contacto dato) {
        verificarDuplicados(raiz, dato);
        this.raiz = insertarContactoRecursivo(this.raiz, dato);
    }

    private ClaseNodoBinario insertarContactoRecursivo(ClaseNodoBinario nodoEnTurno, Contacto dato) {
        if (dato == null) {
            throw new ExcepcionDatoVacio();
        }

        if (nodoEnTurno == null) {
            ClaseNodoBinario nuevoNodo = new ClaseNodoBinario(dato);
            return nuevoNodo;
        }

        int cmp = dato.compareTo(nodoEnTurno.getDato());

        if (cmp == 0) {
            dato.verificarDuplicado(nodoEnTurno.getDato());
            return nodoEnTurno;
        }
        if (cmp < 0) {
            nodoEnTurno.setHijoIzquierdo(insertarContactoRecursivo(nodoEnTurno.getHijoIzquierdo(), dato));
        } else {
            nodoEnTurno.setHijoDerecho(insertarContactoRecursivo(nodoEnTurno.getHijoDerecho(), dato));
        }
        return nodoEnTurno;
    }

    @Override
    public void eliminarContacto(String dato) {
        this.raiz = eliminarContactoRecursivo(this.raiz, dato);
    }

    private ClaseNodoBinario eliminarContactoRecursivo(ClaseNodoBinario nodoEnTurno, String dato) {
        if (nodoEnTurno == null) {
            throw new ExcepcionDatoNoExiste();
        }

        int comparacion = dato.compareToIgnoreCase(nodoEnTurno.getDato().getNombre());

        if (comparacion < 0) {
            nodoEnTurno.setHijoIzquierdo(eliminarContactoRecursivo(nodoEnTurno.getHijoIzquierdo(), dato));
        } else if (comparacion > 0) {
            nodoEnTurno.setHijoDerecho(eliminarContactoRecursivo(nodoEnTurno.getHijoDerecho(), dato));
        } else {
            return eliminarNodo(nodoEnTurno);
        }

        return nodoEnTurno;
    }

    private ClaseNodoBinario eliminarNodo(ClaseNodoBinario nodo) {
        if (nodo.getHijoIzquierdo() == null && nodo.getHijoDerecho() == null) {
            return null;
        }

        if (nodo.getHijoIzquierdo() == null) {
            return nodo.getHijoDerecho();
        }
        if (nodo.getHijoDerecho() == null) {
            return nodo.getHijoIzquierdo();
        }

        Contacto sucesor = buscarSiguienteSucesor(nodo.getHijoDerecho());
        nodo.setDato(sucesor);
        nodo.setHijoDerecho(eliminarContactoRecursivo(nodo.getHijoDerecho(), sucesor.getNombre()));
        return nodo;
    }

    private Contacto buscarSiguienteSucesor(ClaseNodoBinario nodo) {
        while (nodo.getHijoIzquierdo() != null) {
            nodo = nodo.getHijoIzquierdo();
        }
        return nodo.getDato();
    }

    @Override
    public void BuscarPorContacto(String dato) {
        Contacto contactoEncontrado = BuscarPorContactoRecursivo(this.raiz, dato);
        if (contactoEncontrado != null) {
            System.out.println("Contacto Encontrado con exito!!");
            System.out.println("Nombre: " + contactoEncontrado.getNombre()
                    + ", Telefono: " + contactoEncontrado.getTelefono() + ", Correo: "
                    + contactoEncontrado.getCorreo() + "\n");
        } else {
            System.out.println("No se encontro ese contacto\n");
        }
    }

    private Contacto BuscarPorContactoRecursivo(ClaseNodoBinario nodoEnTurno, String dato) {
        if (dato.isEmpty()) {
            throw new ExcepcionDatoVacio();
        }

        if (nodoEnTurno == null) {
            return null;
        }

        Contacto datoEncontrado = null;

        int cmpNombre = dato.compareToIgnoreCase(nodoEnTurno.getDato().getNombre());

        if (cmpNombre == 0) {
            return nodoEnTurno.getDato();
        } else {
            if (cmpNombre < 0) {
                datoEncontrado = BuscarPorContactoRecursivo(nodoEnTurno.getHijoIzquierdo(), dato);
            } else {
                datoEncontrado = BuscarPorContactoRecursivo(nodoEnTurno.getHijoDerecho(), dato);
            }
        }
        return datoEncontrado;
    }

    @Override
    public void mostrarContactos() {
        mostrarRecursivo(raiz);
    }

    private void mostrarRecursivo(ClaseNodoBinario nodo) {
        if (nodo != null) {
            mostrarRecursivo(nodo.getHijoIzquierdo());
            System.out.println(nodo.getDato().getNombre());
            mostrarRecursivo(nodo.getHijoDerecho());
        }
    }

    @Override
    public void BuscarPorTelefono(String dato) {
        Contacto contactoEncontrado = BuscarPorTelefonoRecursivo(this.raiz, dato);
        if (contactoEncontrado != null) {
            System.out.println("Contacto Encontrado con exito!!");
            System.out.println("Nombre: " + contactoEncontrado.getNombre()
                    + ", Telefono: " + contactoEncontrado.getTelefono() + ", Correo: "
                    + contactoEncontrado.getCorreo() + "\n");
        } else {
            System.out.println("No se encontro ese contacto\n");
        }
    }

    private Contacto BuscarPorTelefonoRecursivo(ClaseNodoBinario nodoEnTurno, String dato) {
        if (dato.isEmpty()) {
            throw new ExcepcionDatoVacio();
        }

        if (nodoEnTurno == null) {
            return null;
        }
        if (dato.equalsIgnoreCase(nodoEnTurno.getDato().getTelefono())) {
            return nodoEnTurno.getDato();
        }
        Contacto encontrado = BuscarPorTelefonoRecursivo(nodoEnTurno.getHijoIzquierdo(), dato);
        if (encontrado != null) {
            return encontrado;
        }
        return BuscarPorTelefonoRecursivo(nodoEnTurno.getHijoDerecho(), dato);
    }

    @Override
    public void BuscarPorCorreo(String dato) {
        Contacto contactoEncontrado = BuscarPorCorreoRecursivo(this.raiz, dato);
        if (contactoEncontrado != null) {
            System.out.println("Contacto Encontrado con exito!!");
            System.out.println("Nombre: " + contactoEncontrado.getNombre()
                    + ", Telefono: " + contactoEncontrado.getTelefono() + ", Correo: "
                    + contactoEncontrado.getCorreo() + "\n");
        } else {
            System.out.println("No se encontro ese contacto\n");
        }
    }

    private Contacto BuscarPorCorreoRecursivo(ClaseNodoBinario nodoEnTurno, String dato) {
        if (dato.isEmpty()) {
            throw new ExcepcionDatoVacio();
        }

        if (nodoEnTurno == null) {
            return null;
        }

        if (dato.equalsIgnoreCase(nodoEnTurno.getDato().getCorreo())) {
            return nodoEnTurno.getDato();
        }

        Contacto encontrado = BuscarPorCorreoRecursivo(nodoEnTurno.getHijoIzquierdo(), dato);
        if (encontrado != null) {
            return encontrado;
        }

        return BuscarPorCorreoRecursivo(nodoEnTurno.getHijoDerecho(), dato);
    }

    private void verificarDuplicados(ClaseNodoBinario nodo, Contacto dato) {
        if (nodo == null) {
            return;
        }

        if (dato.getNombre().equalsIgnoreCase(nodo.getDato().getNombre())) {
            throw new ExcepcionDatoVacio("\nEl nombre ya existe: " + dato.getNombre() + "\n");
        }
        if (dato.getTelefono().equalsIgnoreCase(nodo.getDato().getTelefono())) {
            throw new ExcepcionDatoVacio("\nEl teléfono ya existe: " + dato.getTelefono() + "\n");
        }
        if (dato.getCorreo().equalsIgnoreCase(nodo.getDato().getCorreo())) {
            throw new ExcepcionDatoVacio("\nEl correo ya existe: " + dato.getCorreo() + "\n");
        }
        verificarDuplicados(nodo.getHijoIzquierdo(), dato);
        verificarDuplicados(nodo.getHijoDerecho(), dato);
    }

    public void mostrarArbol() {
        mostrarArbolRecursivo(this.raiz, 0);
    }

    private void mostrarArbolRecursivo(ClaseNodoBinario root, int nivel) {
        if (root == null) {
            return;
        }
        mostrarArbolRecursivo(root.getHijoDerecho(), nivel + 1);
        for (int i = 0; i < nivel; i++) {
            System.out.print("    ");
        }
        System.out.println(root.getDato().toString());
        mostrarArbolRecursivo(root.getHijoIzquierdo(), nivel + 1);
    }

}
