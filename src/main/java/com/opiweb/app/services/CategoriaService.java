package com.opiweb.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.opiweb.app.domain.Categoria;
import com.opiweb.app.repositories.CategoriaRepository;


@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;
    
     public List<Categoria> obtenerTodos() {
        return categoriaRepository.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    public Categoria obtenerPorNombre(String nombre) {
        return categoriaRepository.findByNombre(nombre);
    }
}


