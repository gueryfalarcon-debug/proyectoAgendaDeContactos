/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package InterfaceArbolContactos;

import ClaseNodo.ClaseNodoBinario;
import ClaseContacto.Contacto;
/**
 *
 * @author guery
 */
public interface IArbolDeContactos {
    
    void insertarContacto(Contacto dato);
    void eliminarContacto(String dato);
    public void BuscarPorContacto(String dato);
    public void BuscarPorTelefono(String dato);
    public void BuscarPorCorreo(String dato);
    public void mostrarContactos();
    
}
