/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package Excepciones;

/**
 *
 * @author guery
 */
public class ExcepcionDatoNoExiste extends  RuntimeException {

    /**
     * Creates a new instance of <code>ExcepcionDatoNoExiste</code> without
     * detail message.
     */
    public ExcepcionDatoNoExiste() {
        super("Contacto a eliminar no existe");
    }

    /**
     * Constructs an instance of <code>ExcepcionDatoNoExiste</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ExcepcionDatoNoExiste(String msg) {
        super(msg);
    }
}
