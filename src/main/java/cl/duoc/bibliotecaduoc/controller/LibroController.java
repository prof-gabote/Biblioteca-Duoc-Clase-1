package cl.duoc.bibliotecaduoc.controller;

import org.springframework.web.bind.annotation.RestController;

import cl.duoc.bibliotecaduoc.model.Libro;
import cl.duoc.bibliotecaduoc.service.LibroService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LibroController {

    private final LibroService servicio;

    @GetMapping("/libros")
    public List<Libro> obtenerTodos() {
        return servicio.obtenerTodos();
    }

    @GetMapping("/libros/{id}")
    public Libro obtenerLibroPorId (@PathVariable int id) {
        return servicio.obtenerLibroPorId(id);
    }

    @PostMapping("/libros")
    public ResponseEntity<Libro> guardarLibro(@RequestBody Libro libro) {
        return ResponseEntity.status(201).body(servicio.guardarLibro(libro));
    }

    @PutMapping("/libros")
    public Libro actualizarLibro(@RequestBody Libro libro) {
        return servicio.actualizarLibro(libro);
    }

    @DeleteMapping("/libros/{id}")
    public ResponseEntity<String> borrarLibro (@PathVariable int id){
        if ( servicio.borrarLibro(id)) {
            return ResponseEntity.status(204).body("Libro borrado");
        }
        return ResponseEntity.badRequest().body("Libro no existe.");
       
    }


    



    
    

}
