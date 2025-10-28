/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejecutador;

import ArbolDeContactos.ArbolContactos;
import ClaseContacto.Contacto;
import Excepciones.ExcepcionDatoNoExiste;
import Excepciones.ExcepcionDatoVacio;

import java.util.Scanner;

/**
 *
 * @author guery
 */
public class main {

    public static void main(String[] args) {
        Scanner write = new Scanner(System.in);
        ArbolContactos agenda = new ArbolContactos();
        boolean salir = false;
        String nombre = "";
        String telefono = "";
        String correo = "";

        while (!salir) {
            System.out.println("/---AGENDA DE CONTACTOS---/");

            System.out.println("1. Agregar Contacto");
            System.out.println("2. Eliminar Contacto");
            System.out.println("3. Buscar Por Nombre");
            System.out.println("4. Buscar Por Telefono");
            System.out.println("5. Buscar Por Correo");
            System.out.println("6. Mostrar Contactos");
            System.out.println("7. Mostrar Arbol");
            System.out.println("8. Salir");
            System.out.println("");
            System.out.println("Elija una opcion:");
            String opcion = write.nextLine();

            switch (opcion) {
                case "1":
                    System.out.println("\n/---Agregar un contacto nuevo---/");
                    System.out.println("Nombre: ");
                    nombre = write.nextLine();
                    System.out.println("Teléfono: ");
                    telefono = write.nextLine();
                    System.out.println("Correo: ");
                    correo = write.nextLine();
                    try {
                        Contacto nuevo = new Contacto(nombre, telefono, correo);
                        agenda.insertarContacto(nuevo);
                        System.out.println("Contacto " + nombre + " agregado exitosamente\n");
                    } catch (ExcepcionDatoVacio e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case "2":
                    System.out.println("/---Eliminar un contacto---/");
                    System.out.println("Escriba el nombre del contacto a eliminar: ");
                    nombre = write.nextLine();
                    try {
                        agenda.eliminarContacto(nombre);
                        System.out.println("Contacto " + nombre + " eliminado exitosamente.\n");
                    } catch (ExcepcionDatoNoExiste e) {
                        System.out.println("Error: " + e.getMessage() + "\n");
                    }
                    break;

                case "3":
                    System.out.println("/---Buscar contacto por Nombre---/");
                    System.out.println("Escriba el nombre del contacto a buscar: ");
                    nombre = write.nextLine();
                    try {
                        agenda.BuscarPorContacto(nombre);
                    } catch (ExcepcionDatoVacio e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case "4":
                    System.out.println("/---Buscar contacto por Telefono---/");
                    System.out.println("Escriba el telefono del contacto a buscar: ");
                    telefono = write.nextLine();
                    try {
                        agenda.BuscarPorTelefono(telefono);
                    } catch (ExcepcionDatoVacio e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "5":
                    System.out.println("/---Buscar contacto por Correo---/");
                    System.out.println("Escriba el correo del contacto a buscar: ");
                    correo = write.nextLine();
                    try {
                        agenda.BuscarPorCorreo(correo);
                    } catch (ExcepcionDatoVacio e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "6":
                    System.out.println("/---Lista de contactos---/");
                    agenda.mostrarContactos();
                    System.out.println("1"
                            + "");
                    break;
                    
                case "7":
                    System.out.println("\n/---Arbol de contactos por nombre ---/");
                    agenda.mostrarArbol();
                    System.out.println();
                    break;

                case "8":
                    salir = true;
                    System.out.println("¡Adiós!");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }

    }
}
