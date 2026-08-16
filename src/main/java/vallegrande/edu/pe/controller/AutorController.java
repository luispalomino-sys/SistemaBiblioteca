package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Autor;
import java.util.ArrayList;
import java.util.List;

public class AutorController {
    private List<Autor> listaAutores;

    public AutorController() {
        this.listaAutores = new ArrayList<>();
    }

    // Registrar autor con validación básica de nombre no vacío
    public boolean registrarAutor(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false; // Validación fallida
        }
        listaAutores.add(new Autor(nombre.trim()));
        return true; // Registro exitoso
    }

    public List<Autor> listarAutores() {
        return listaAutores;
    }
}