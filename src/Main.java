import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        biblioteca.agregarLibro(new Libro("001", "Re:zero", "tappei nagatsuki"));
        biblioteca.agregarLibro(new Libro("002", "Cien anos de soledad", "Emilio Marquez"));
        biblioteca.agregarLibro(new Libro("003", "La divina comedia", "zack snyder"));
        biblioteca.agregarLibro(new Libro("004", "La casa del tamalero", "Emi Gomez"));
        biblioteca.agregarLibro(new Libro("005", "it", "Julio Cortazar"));

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n------ SISTEMA DE BIBLIOTECA -------");
            System.out.println("1. Consultar libro");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Verificar inventario");
            System.out.println("5. Listar libros disponibles");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            System.out.println("\n-------------------------------------");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el ISBN del libro: ");
                    String isbnConsulta = scanner.nextLine();
                    Libro libroConsulta = biblioteca.consultarLibro(isbnConsulta);
                    if (libroConsulta != null) {
                        System.out.println("\nLibro encontrado:");
                        System.out.println(libroConsulta);
                        System.out.println("Disponible: " + (libroConsulta.isDisponible() ? "SI" : "NO"));
                    } else {
                        System.out.println("Libro no encontrado.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el ISBN del libro a prestar: ");
                    String isbnPrestar = scanner.nextLine();
                    System.out.print("Ingrese la fecha limite de devolucion (dd/MM/yyyy): ");
                    String fechaLimiteStr = scanner.nextLine();
                    try {
                        LocalDate fechaLimite = LocalDate.parse(fechaLimiteStr, formato);
                        if (biblioteca.prestarLibro(isbnPrestar, fechaLimite)) {
                            System.out.println("Libro prestado exitosamente. Fecha limite: " + fechaLimite);
                        } else {
                            System.out.println("No se puede prestar el libro. Puede no existir o no estar disponible.");
                        }
                    } catch (Exception e) {
                        System.out.println("Formato de fecha invalido. Use dd/MM/yyyy");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el ISBN del libro a devolver: ");
                    String isbnDevolver = scanner.nextLine();
                    System.out.print("Ingrese la fecha de devolucion (dd/MM/yyyy): ");
                    String fechaDevolucionStr = scanner.nextLine();
                    try {
                        LocalDate fechaDevolucion = LocalDate.parse(fechaDevolucionStr, formato);
                        String resultado = biblioteca.devolverLibro(isbnDevolver, fechaDevolucion);
                        System.out.println("\n" + resultado);
                    } catch (Exception e) {
                        System.out.println("Formato de fecha invalido. Use dd/MM/yyyy");
                    }
                    break;

                case 4:
                    biblioteca.verificarInventario();
                    break;

                case 5:
                    biblioteca.listarDisponibles();
                    break;

                case 6:
                    continuar = false;
                    System.out.println("Gracias por usar el sistema de biblioteca");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
            }
        }


        scanner.close();
    }
}
