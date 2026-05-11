/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.ups.sistemadebiblioteca;

import java.util.Scanner;

import ec.upd.edu.ec.clases.Autor;
import ec.upd.edu.ec.clases.Bibliotecario;
import ec.upd.edu.ec.clases.Libro;
import ec.upd.edu.ec.clases.Multa;
import ec.upd.edu.ec.clases.Persona;
import ec.upd.edu.ec.clases.Prestamo;
import ec.upd.edu.ec.clases.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Caloo
 */
public class SistemaDeBiblioteca {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int op = 0;

        Usuario usuario = null;
        Bibliotecario bibliotecario = null;
        Libro libro = null;
        Prestamo prestamo = null;

        do {
            System.out.println("|-----------------------------------------------|");
            System.out.println("|\t  SISTEMA DE BIBLIOTECA           \t|");
            System.out.println("|-----------------------------------------------|");
            System.out.println("|\t1. Crear Usuario                  \t|");
            System.out.println("|\t2. Crear Bibliotecario             \t|");
            System.out.println("|\t3. Crear Libro y Autor             \t|");
            System.out.println("|\t4. Registrar Prestamo de Libro         \t|");
            System.out.println("|\t5. Registrar Devolucion de Libro\t|");
            System.out.println("|\t6. Salir                           \t|");
            System.out.println("|-----------------------------------------------|");
            System.out.print("Elige una opcion(1 al 6): ");
            op = teclado.nextInt();
            teclado.nextLine();

            switch (op) {
                case 1:
                    System.out.println("\n--- 1. CREAR USUARIO ---");
                    System.out.print("Nombre: ");
                    String nombreUsu = teclado.nextLine();
                    System.out.print("Cédula: ");
                    String cedulaUsu = teclado.nextLine();
                    System.out.print("Correo: ");
                    String correo = teclado.nextLine();

                    usuario = new Usuario(correo, nombreUsu, cedulaUsu, "0999999999", "Dirección");
                    System.out.println("Usuario " + usuario.getNombre() + " creado con exito");
                    break;
                case 2:
                    System.out.println("\n--- 2. CREAR BIBLIOTECARIO ---");
                    System.out.print("Nombre del empleado: ");
                    String nombreBib = teclado.nextLine();
                    System.out.print("ID Empleado: ");
                    String id = teclado.nextLine();

                    bibliotecario = new Bibliotecario(id, 482.00, nombreBib, "0102030405", "0988888888", "Centro");
                    System.out.println("Bibliotecario " + bibliotecario.getNombre() + " creado con exito");
                    break;

                case 3:
                    System.out.println("\n--- 3. CREAR LIBRO Y AUTOR ---");
                    System.out.print("Titulo del Libro: ");
                    String titulo = teclado.nextLine();
                    System.out.print("Nombre del Autor: ");
                    String nomAutor = teclado.nextLine();

                    Autor autor = new Autor(nomAutor, "Ecuatoriano");
                    libro = new Libro("978-0307474728", titulo, "Ficción", true);
                    libro.agregarAutor(autor);

                    System.out.println("Libro '" + libro.getTitulo() + "' registrado correctamente");
                    if (bibliotecario != null) {
                        bibliotecario.registrarLibro();
                    }
                    break;

                case 4:
                    System.out.println("\n--- 4. REGISTRAR PRESTAMO ---");
                    if (usuario == null || bibliotecario == null || libro == null) {
                        System.out.println("Error: Debes crear Usuario, Bibliotecario y Libro primero.");
                    } else if (!libro.isEstadoDisponible()) {
                        System.out.println("Error: El libro ya se encuentra prestado.");
                    } else {
                        usuario.solicitarPrestamo(libro);
                        bibliotecario.registrarPrestamo(usuario, libro);
                        LocalDate fechaHoy = LocalDate.now();
                        LocalDate fechaMax = fechaHoy.plusDays(5);

                        prestamo = new Prestamo(fechaHoy, fechaMax, libro, bibliotecario, usuario);
                        libro.actualizarEstadoDisponible();

                        System.out.println("Prestamo exitoso");
                        prestamo.generarComprobante();
                    }
                    break;

                case 5:
                    System.out.println("\n--- 5. REGISTRAR DEVOLUCION ---");
                    if (prestamo == null) {
                        System.out.println("Error: No hay préstamos activos.");
                    } else {
                        System.out.print("¿Cuantos días de retraso tiene? (0 si está a tiempo): ");
                        int diasRetraso = teclado.nextInt();
                        teclado.nextLine();

                        if (diasRetraso > 0) {
                            System.out.println("\nRetraso Activo. Generando multa");
                            prestamo.generarMulta(1, diasRetraso, 0.0, "Pendiente");
                            prestamo.getMulta().calcularValor(1.50);

                            System.out.println("Multa a pagar: $" + prestamo.getMulta().getValorTotal());
                            prestamo.getMulta().pagarMulta();
                            System.out.println("Multa pagada exitosamente");
                        }

                        prestamo.getElLibro().actualizarEstadoDisponible();
                        prestamo = null;
                        System.out.println("Libro devuelto correctamente");
                    }
                    break;

                case 6:
                    System.out.println("\nSaliendo del sistema...");
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intente con un numero del 1 al 6.");
                    break;
            }
        } while (op != 6);
        teclado.close();
    }
}
