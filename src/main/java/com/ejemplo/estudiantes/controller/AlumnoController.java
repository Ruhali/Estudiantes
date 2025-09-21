package com.ejemplo.estudiantes.controller;

import com.ejemplo.estudiantes.model.Alumno;
import com.ejemplo.estudiantes.service.AlumnoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    // GET todos
    @GetMapping
    public List<Alumno> getAll() {
        return alumnoService.getAll();
    }

    // GET por id
    @GetMapping("/{id}")
    public Alumno getById(@PathVariable Long id) {
        return alumnoService.getById(id).orElse(null);
    }

    // POST (crear)
    @PostMapping
    public Alumno create(@RequestBody Alumno alumno) {
        return alumnoService.save(alumno);
    }

    // PUT (actualizar)
    @PutMapping("/{id}")
    public Alumno update(@PathVariable Long id, @RequestBody Alumno alumno) {
        return alumnoService.getById(id)
                .map(a -> {
                    a.setNombre(alumno.getNombre());
                    a.setFechaNacimiento(alumno.getFechaNacimiento());
                    a.setEdad(alumno.getEdad());
                    a.setGrado(alumno.getGrado());
                    a.setCorreo(alumno.getCorreo());
                    a.setUsuario(alumno.getUsuario());
                    a.setContrasena(alumno.getContrasena());
                    return alumnoService.save(a);
                })
                .orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        alumnoService.delete(id);
    }
}
