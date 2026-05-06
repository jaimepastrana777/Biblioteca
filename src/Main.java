import jakarta.persistence.*;

public class Main {
    public static void main(String[] args) {
        // El nombre debe coincidir con el 'name' del persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("biblioteca.odb");
        LibroDAO dao = new LibroDAO(emf);

        // Comprobamos si la base de datos ya tiene libros para no duplicarlos
        if (dao.contarLibrosDiferentes() == 0) {
            System.out.println("Base de datos vacía. Insertando libros de prueba...");
            // Inserts del PDF [cite: 36-62]
            dao.insertarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", "978-8437604947", 1967, "Novela", 45.50, 5, true));
            dao.insertarLibro(new Libro("Sapiens", "Yuval Noah Harari", "978-0062316097", 2011, "Ensayo", 30.00, 12, true));
            dao.insertarLibro(new Libro("El resplandor", "Stephen King", "978-0307743657", 1977, "Terror", 22.00, 2, false));
            dao.insertarLibro(new Libro("El principito", "Antoine de Saint-Exupéry", "978-0156012195", 1943, "Infantil", 15.00, 20, true));
            dao.insertarLibro(new Libro("La ciudad de los prodigios", "Eduardo Mendoza", "978-8432205552", 1986, "Novela", 18.90, 8, false));
            dao.insertarLibro(new Libro("It", "Stephen King", "978-1501142970", 1986, "Terror", 35.00, 4, true));
            dao.insertarLibro(new Libro("Breve historia del tiempo", "Stephen Hawking", "978-0553380163", 1988, "Ensayo", 28.00, 1, false));
            dao.insertarLibro(new Libro("Harry Potter y la piedra filosofal", "J.K. Rowling", "978-8478884451", 1997, "Infantil", 40.00, 15, true));
            dao.insertarLibro(new Libro("Patria", "Fernando Aramburu", "978-8490663196", 2016, "Novela", 24.50, 10, true));
            dao.insertarLibro(new Libro("El código Da Vinci", "Dan Brown", "978-0307474278", 2003, "Novela", 12.00, 25, true));
        }

        // --- EJECUCIÓN DE CONSULTAS ---
        System.out.println("Total de libros diferentes: " + dao.contarLibrosDiferentes());
        System.out.println("Precio medio de la biblioteca: " + dao.precioMedio() + "€");

        System.out.println("\nLibros con menos de 3 ejemplares:");
        dao.obtenerPocosEjemplares().forEach(System.out::println);

        emf.close();
    }
}