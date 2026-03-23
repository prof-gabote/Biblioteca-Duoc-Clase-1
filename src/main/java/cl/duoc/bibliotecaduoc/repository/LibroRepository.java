package cl.duoc.bibliotecaduoc.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import cl.duoc.bibliotecaduoc.model.Libro;

@Repository
public class LibroRepository {

        private List<Libro> listaLibros = new ArrayList<>();

        private LibroRepository() {
                listaLibros.add(new Libro(1, "978-84-376-0494-7", "Cien años de soledad", "Sudamericana",
                                LocalDate.of(1967, 5, 30), "Gabriel García Márquez"));
                listaLibros.add(new Libro(2, "978-84-233-4233-5", "Rayuela", "Sudamericana", LocalDate.of(1963, 6, 28),
                                "Julio Cortázar"));
                listaLibros.add(new Libro(3, "978-84-670-5974-2", "El amor en los tiempos del cólera", "Debolsillo",
                                LocalDate.of(1985, 9, 5), "Gabriel García Márquez"));
                listaLibros.add(new Libro(4, "978-84-233-4233-5", "Rayuela", "Sudamericana", LocalDate.of(1963, 6, 28),
                                "Julio Cortázar"));
                listaLibros.add(new Libro(5, "978-84-670-5974-2", "El amor en los tiempos del cólera", "Debolsillo",
                                LocalDate.of(1985, 9, 5), "Gabriel García Márquez"));
        }

        public List<Libro> findAll() {
                return listaLibros;
        }

        public Libro findById(int id) {
                return listaLibros.stream().filter(
                                libro -> libro.getId() == id).findFirst().orElse(null);
        }

        public Libro save (Libro libro){
                listaLibros.add(libro);
                return libro;
        }

        public Libro update (Libro libro){

                Libro libroBuscado = findById(libro.getId());
                if (libroBuscado != null) {
                        listaLibros.remove(libroBuscado);
                        listaLibros.add(libro);
                }

                return null;
        }

        public boolean delete (int id){

                Libro libroPorBorrar = findById(id);
                if (libroPorBorrar != null) {
                        listaLibros.remove(libroPorBorrar);
                        return true;
                }

                return false;
        }
}
