package Biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido a la Biblioteca, que desea hacer?");
        System.out.println("1. Añadir libro");
        System.out.println("2. Buscar libro");
        System.out.println("3. Prestar libro");
        System.out.println("4. Devolver libro");
        System.out.println("5. Salir");

        int id_libro = 0;

        switch (scanner.nextInt()) {
            case 1:
                System.out.println("Generando un id al libro...");
                id_libro += 1;
                scanner.nextLine(); // Consumir la nueva línea
                System.out.println("Ingrese el nombre del libro:");
                String nombre = scanner.nextLine();
                System.out.println("Ingrese el autor del libro:");
                String autor = scanner.nextLine();
                System.out.println("Ingrese el genero del libro:");
                String genero = scanner.nextLine();
                System.out.println("Ingrese el año de publicación del libro:");
                int añoPublicacion = scanner.nextInt();

                Libro nuevoLibro = Libro.añadirLibro(id_libro, nombre, autor, genero, añoPublicacion, true);
                System.out.println("Libro añadido: " + nuevoLibro.getNombre() + " por " + nuevoLibro.getAutor());
                break;
            case 2:
                // Lógica para buscar libro
                break;
            case 3:
                // Lógica para prestar libro
                break;
            case 4:
                // Lógica para devolver libro
                break;
            case 5:
                System.out.println("Gracias por usar la Biblioteca. ¡Hasta luego!");
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
        }
        scanner.close();
    }
}
