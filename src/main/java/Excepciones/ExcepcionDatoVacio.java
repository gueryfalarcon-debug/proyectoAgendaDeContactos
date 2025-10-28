/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package Excepciones;

/**
 *
 * @author guery
 */
public class ExcepcionDatoVacio extends  RuntimeException {

    /**
     * Creates a new instance of <code>ExcepcionDatoVacio</code> without detail
     * message.
     */
    public ExcepcionDatoVacio() {
        super("Los datos agregados estan vacios.");
    }

    /**
     * Constructs an instance of <code>ExcepcionDatoVacio</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ExcepcionDatoVacio(String msg) {
        super(msg);
    }
}
