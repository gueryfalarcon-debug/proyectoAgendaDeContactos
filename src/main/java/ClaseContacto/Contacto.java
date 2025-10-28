/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseContacto;

import Excepciones.ExcepcionDatoVacio;
import Excepciones.ExcepcionDatoYaExiste;

/**
 *
 * @author guery
 */
public class Contacto implements Comparable<Contacto> {

    private String Nombre;
    private String Telefono;
    private String Correo;

    public Contacto(String nombre, String telefono, String correo) {
        if (nombre == null || nombre.isEmpty()) {
            throw new ExcepcionDatoVacio("El nombre no puede estar vacío o ser nulo.");
        }
        if (telefono == null || telefono.isEmpty()) {
            throw new ExcepcionDatoVacio("El teléfono no puede estar vacío o ser nulo.");
        }
        if (correo == null || correo.isEmpty()) {
            throw new ExcepcionDatoVacio("El correo no puede estar vacío o ser nulo.");
        }
        this.Nombre = nombre;
        this.Telefono = telefono;
        this.Correo = correo;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getTelefono() {
        return Telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    @Override
    public String toString() {
        return "Nombre: " + Nombre + ", Teléfono: " + Telefono + ", Correo: " + Correo;
    }

    @Override
    public int compareTo(Contacto otro) {
        return this.Nombre.compareTo(otro.Nombre);
    }

    public void verificarDuplicado(Contacto otro) {
        if (this.Nombre.equals(otro.Nombre)) {
            throw new ExcepcionDatoYaExiste("nombre", this.Nombre);
        }
        if (this.Telefono.equals(otro.Telefono)) {
            throw new ExcepcionDatoYaExiste("teléfono", this.Telefono);
        }
        if (this.Correo.equals(otro.Correo)) {
            throw new ExcepcionDatoYaExiste("correo", this.Correo);
        }

    }
}
