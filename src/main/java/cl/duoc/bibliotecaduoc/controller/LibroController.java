package cl.duoc.bibliotecaduoc.controller;

import org.springframework.web.bind.annotation.RestController;

import cl.duoc.bibliotecaduoc.model.Libro;
import cl.duoc.bibliotecaduoc.service.LibroService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LibroController {

    private final LibroService servicio;

    @GetMapping("/libros")
    public List<Libro> obtenerTodos() {
        return servicio.obtenerTodos();
    }
    

}
