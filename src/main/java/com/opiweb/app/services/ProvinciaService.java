package com.opiweb.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.opiweb.app.domain.Provincia;
import com.opiweb.app.repositories.ProvinciaRepository;

@Service
public class ProvinciaService {
       @Autowired
    private ProvinciaRepository provinciaRepository;
    
     public List<Provincia> obtenerTodos() {
        return provinciaRepository.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    public Provincia obtenerPorNombre(String nombre) {
        return provinciaRepository.findByNombre(nombre);
    }

    public Provincia obtenerPorId(Long id) {
        return provinciaRepository.findById(id).orElse(null);
    }
}
