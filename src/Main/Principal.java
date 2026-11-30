
package Main;

import java.util.Scanner;

import Implements.Agenda;
import Models.Contactos;

public class Principal {

    public static void main(String[] args) {

        int menu, id, opcionBusqueda;
        String nombre, nombreNuevo;
        String numero;

        Scanner sc = new Scanner(System.in);

        Agenda Agen = new Agenda();

        do {

            System.out.println("\n========= AGENDA DE CONTACTOS =========");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Mostrar todos los contactos");
            System.out.println("4. Editar nombre de contacto");
            System.out.println("5. Eliminar contacto");
            System.out.println("6. Mostrar total de contactos");
            System.out.println("7. Salir");
            System.out.println("Selecciona una opción:");

            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {

                case 1:

                    System.out.println("Ingresa el nombre del contacto");
                    nombre = sc.nextLine();

                    System.out.println("Ingresa el apellido del contacto");
                    String apellido = sc.nextLine();

                    System.out.println("Ingresa el número del contacto");
                    numero = sc.nextLine();

                    Contactos contacto = new Contactos(nombre, apellido, numero);

                    Agen.registrar(contacto);

                    break;

                case 2:

                    System.out.println("¿Cómo deseas buscar?");
                    System.out.println("1. Buscar por nombre");
                    System.out.println("2. Buscar por número");

                    opcionBusqueda = sc.nextInt();
                    sc.nextLine();

                    Contactos encontrado = null;

                    if (opcionBusqueda == 1) {

                        System.out.println("Ingresa el nombre:");
                        nombre = sc.nextLine();

                        encontrado = Agen.buscarNombre(nombre);

                    } else if (opcionBusqueda == 2) {

                        System.out.println("Ingresa el número:");
                        numero = sc.nextLine();

                        encontrado = Agen.buscarNum(numero);

                    } else {

                        System.out.println("Opción no válida");
                        break;
                    }

                    if (encontrado != null) {
                        System.out.println("Contacto encontrado:");
                        System.out.println(encontrado);
                    } else {
                        System.out.println("No se encontró el contacto");
                    }

                    break;

                case 3:

                    Agen.mostrar();

                    break;

                case 4:

                    System.out.println("Ingresa el nombre actual:");
                    nombre = sc.nextLine();

                    System.out.println("Ingresa el nombre nuevo:");
                    nombreNuevo = sc.nextLine();

                    Contactos editado = Agen.editarNombre(nombre, nombreNuevo);

                    if (editado != null) {
                        System.out.println("Nombre actualizado correctamente");
                        System.out.println(editado);
                    } else {
                        System.out.println("No se encontró el contacto");
                    }

                    break;

                case 5:

                    System.out.println("Ingresa el ID del contacto que deseas eliminar:");
                    id = sc.nextInt();
                    sc.nextLine();

                    Agen.eliminar(id);

                    System.out.println("Solicitud de eliminación realizada");

                    break;

                case 6:

                    System.out.println("Total de contactos: " + Agen.size());

                    break;

                case 7:

                    System.out.println("Has salido de la aplicación");

                    break;

                default:

                    System.out.println("Opción no válida");

                    break;

            } // switch

        } while (menu != 7);

        sc.close();

    } // main

} // class Principal

