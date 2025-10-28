/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package Excepciones;

/**
 *
 * @author guery
 */
public class ExcepcionDatoYaExiste extends  RuntimeException {
    private String campoRepetido;
    private String valorRepetido;

    /**
     * Creates a new instance of <code>ExcepcionDatoYaExiste</code> without
     * detail message.
     */
    public ExcepcionDatoYaExiste(String campoRepetido, String valorRepetido) {
        super("El " + campoRepetido + " "+ valorRepetido +" ya existe.");
        this.campoRepetido = campoRepetido;
        this.valorRepetido = valorRepetido;
    }

    /**
     * Constructs an instance of <code>ExcepcionDatoYaExiste</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public ExcepcionDatoYaExiste(String msg) {
        super(msg);
    }
}
