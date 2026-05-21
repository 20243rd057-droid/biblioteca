import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Libro {
    private String isbn;
    private String titulo;
    private boolean disponible;
    private LocalDate fechaLimite;

    public Libro(String isbn, String titulo, String autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.disponible = true;
        this.fechaLimite = null;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }


    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + " | Titulo: " + titulo  + " | Disponible: " + disponible;
    }
}

class Biblioteca {
    private List<Libro> libros;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public Libro consultarLibro(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public boolean prestarLibro(String isbn, LocalDate fechaLimite) {
        Libro libro = consultarLibro(isbn);
        if (libro != null && libro.isDisponible()) {
            libro.setDisponible(false);
            libro.setFechaLimite(fechaLimite);
            return true;
        }
        return false;
    }

    public String devolverLibro(String isbn, LocalDate fechaDevolucion) {
        Libro libro = consultarLibro(isbn);
        if (libro != null && !libro.isDisponible()) {
            LocalDate fechaLimite = libro.getFechaLimite();
            libro.setDisponible(true);
            libro.setFechaLimite(null);

            if (fechaDevolucion.isAfter(fechaLimite)) {
                long diasRetraso = java.time.temporal.ChronoUnit.DAYS.between(fechaLimite, fechaDevolucion);
                double multa = diasRetraso * 5.0;
                return "MULTA: El libro fue devuelto " + diasRetraso + " dias atrasado. Multa: $" + multa;
            } else {
                return "Libro devuelto a tiempo. Sin multa.";
            }
        }
        return "Libro no encontrado o no esta en prestamo.";
    }

    public void verificarInventario() {
        System.out.println("\n------ INVENTARIO DE LA BIBLIOTECA ------");
        for (Libro libro : libros) {
            String estado = libro.isDisponible() ? "DISPONIBLE" : "PRESTADO";
            System.out.println(libro + " | Estado: " + estado);
        }
        System.out.println("----------------------------------------------\n");
    }

    public void listarDisponibles() {
        System.out.println("\n------------- LIBROS DISPONIBLES ---------");
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println(libro);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay libros disponibles.");
        }
        System.out.println("--------------------------------\n");
    }

    public List<Libro> obtenerLibros() {
        return libros;
    }
}
