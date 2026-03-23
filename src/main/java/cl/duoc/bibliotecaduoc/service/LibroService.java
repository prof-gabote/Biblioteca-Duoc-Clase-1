package cl.duoc.bibliotecaduoc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.bibliotecaduoc.model.Libro;
import cl.duoc.bibliotecaduoc.repository.LibroRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibroService {

    private final LibroRepository repositorio;

    public List<Libro> obtenerTodos() {
        return repositorio.findAll();
    }

    public Libro obtenerLibroPorId(int id) {

        if (id > 0) {
            return repositorio.findById(id);
        }

        return null;

    }

    public Libro guardarLibro (Libro libro){
        if (libro != null && !libro.getTitulo().isEmpty()) {
            return repositorio.save(libro);
        }

        return null;
    }

    public Libro actualizarLibro (Libro libro){
        if (libro != null && libro.getId() > 0) {
            repositorio.update(libro);
        }

        return null;
    }

    public boolean borrarLibro (int id){
        if (id > 0) {
            return repositorio.delete(id);
        }

        return false;
    }
}
