package vista;

import java.util.Scanner;
import estructura.ArbolBST;
import modelo.Libro;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBST arbol = new ArbolBST();

        int opcion;

        do {
            System.out.println("\n============================================");
            System.out.println("   SISTEMA DE GESTIÓN DE BIBLIOTECA (BST)");
            System.out.println("============================================");
            System.out.println("1. Registrar nuevo libro");
            System.out.println("2. Buscar libro por autor");
            System.out.println("3. Listar libros (InOrden)");
            System.out.println("4. Listar libros (PreOrden)");
            System.out.println("5. Listar libros (PostOrden)");
            System.out.println("6. Estadísticas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();

                    System.out.print("Año: ");
                    int anio = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Categoría: ");
                    String categoria = sc.nextLine();

                    try {
                        arbol.insertar(new Libro(isbn, titulo, autor, editorial, anio, categoria));
                        System.out.println("Libro registrado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 2:
                    System.out.print("Autor a buscar: ");
                    String autorBuscar = sc.nextLine();

                    Libro libro = arbol.buscar(autorBuscar);

                    if (libro != null)
                        System.out.println(libro);
                    else
                        System.out.println("Autor no encontrado.");

                    break;

                case 3:
                    System.out.println("\n--- LISTA INORDEN (Alfabético) ---");
                    arbol.inOrden();
                    break;

                case 4:
                    System.out.println("\n--- LISTA PREORDEN ---");
                    arbol.preOrden();
                    break;

                case 5:
                    System.out.println("\n--- LISTA POSTORDEN ---");
                    arbol.postOrden();
                    break;

                case 6:
                    System.out.println("\n--- ESTADÍSTICAS ---");
                    System.out.println("Total de libros: " + arbol.contarNodos());
                    System.out.println("Altura del árbol: " + arbol.altura());

                    if (arbol.contarNodos() > 0) {
                        System.out.println("Autor primero alfabéticamente: " 
                            + arbol.encontrarMinimo().getAutor());
                        System.out.println("Autor último alfabéticamente: " 
                            + arbol.encontrarMaximo().getAutor());
                    }

                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
