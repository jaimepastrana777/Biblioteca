import jakarta.persistence.*;
import java.util.List;

public class LibroDAO {
    private EntityManagerFactory emf;

    public LibroDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarLibro(Libro libro) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(libro);
        em.getTransaction().commit();
        em.close();
    }

    public void borrarLibro(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Libro l = em.find(Libro.class, id);
        if (l != null) em.remove(l);
        em.getTransaction().commit();
        em.close();
    }

    public Libro obtenerLibro(int id) {
        EntityManager em = emf.createEntityManager();
        Libro l = em.find(Libro.class, id);
        em.close();
        return l;
    }

    public List<Libro> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        List<Libro> lista = em.createQuery("SELECT l FROM Libro l", Libro.class).getResultList();
        em.close();
        return lista;
    }

    public List<Libro> obtenerPorGenero(String genero) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l WHERE l.genero = :g", Libro.class);
        q.setParameter("g", genero);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerPocosEjemplares() {
        EntityManager em = emf.createEntityManager();
        List<Libro> res = em.createQuery("SELECT l FROM Libro l WHERE l.ejemplaresDisponibles < 3", Libro.class).getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtenerDesde2000() {
        EntityManager em = emf.createEntityManager();
        List<Libro> res = em.createQuery("SELECT l FROM Libro l WHERE l.anyoPublicacion >= 2000", Libro.class).getResultList();
        em.close();
        return res;
    }

    public List<Libro> buscarPorAutor(String texto) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l WHERE l.autor LIKE :t", Libro.class);
        q.setParameter("t", "%" + texto + "%");
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public List<Libro> obtener5MasCaros() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Libro> q = em.createQuery("SELECT l FROM Libro l ORDER BY l.precio DESC", Libro.class);
        q.setMaxResults(5);
        List<Libro> res = q.getResultList();
        em.close();
        return res;
    }

    public long contarLibrosDiferentes() {
        EntityManager em = emf.createEntityManager();
        long count = em.createQuery("SELECT COUNT(l) FROM Libro l", Long.class).getSingleResult();
        em.close();
        return count;
    }

    public Double precioMedio() {
        EntityManager em = emf.createEntityManager();
        Double avg = em.createQuery("SELECT AVG(l.precio) FROM Libro l", Double.class).getSingleResult();
        em.close();
        return avg;
    }

    public Libro obtenerMasAntiguo() {
        EntityManager em = emf.createEntityManager();
        Libro l = em.createQuery("SELECT l FROM Libro l ORDER BY l.anyoPublicacion ASC", Libro.class)
                .setMaxResults(1).getSingleResult();
        em.close();
        return l;
    }

    public List<Object[]> contarPorGenero() {
        EntityManager em = emf.createEntityManager();
        List<Object[]> res = em.createQuery("SELECT l.genero, COUNT(l) FROM Libro l GROUP BY l.genero").getResultList();
        em.close();
        return res;
    }

    public List<Object[]> precioMedioPorGenero() {
        EntityManager em = emf.createEntityManager();
        List<Object[]> res = em.createQuery("SELECT l.genero, AVG(l.precio) FROM Libro l GROUP BY l.genero").getResultList();
        em.close();
        return res;
    }

    public List<String> generosConMuchoStock() {
        EntityManager em = emf.createEntityManager();
        List<String> res = em.createQuery("SELECT l.genero FROM Libro l GROUP BY l.genero HAVING SUM(l.ejemplaresDisponibles) > 100", String.class).getResultList();
        em.close();
        return res;
    }
}
