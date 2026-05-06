import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;

@Entity
public class Libro implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; // Autoincremental [cite: 6]

    private String titulo;
    private String autor;
    private String isbn;
    private int anyoPublicacion;
    private String genero;
    private double precio;
    private int ejemplaresDisponibles;
    private boolean esBestSeller;

    public Libro() {}

    public Libro(String titulo, String autor, String isbn, int anyoPublicacion,
                 String genero, double precio, int ejemplaresDisponibles, boolean esBestSeller) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anyoPublicacion = anyoPublicacion;
        this.genero = genero;
        this.precio = precio;
        this.ejemplaresDisponibles = ejemplaresDisponibles;
        this.esBestSeller = esBestSeller;
    }

    // Getters necesarios para el DAO
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public int getEjemplaresDisponibles() { return ejemplaresDisponibles; }
    public double getPrecio() { return precio; }
    public int getAnyoPublicacion() { return anyoPublicacion; }
    public String getAutor() { return autor; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + titulo + " - " + autor + " (" + genero + ") - " + precio + "€";
    }
}