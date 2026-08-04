package com.inventory.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.model.Categoria;
import com.inventory.repository.CategoriaRepository;
import com.inventory.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService{
    
    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> listar(){
        return categoriaRepository.findAll();
    }

    @Override
    public Categoria buscarPorId(Long id){
        return categoriaRepository.findById(id).orElse(null);
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria actualizar(Long id, Categoria categoria) {
        Categoria categoriaExistence = categoriaRepository.findById(id).orElse(null);

        if(categoriaExistence != null){

            categoriaExistence.setNombre(categoria.getNombre());
            categoriaExistence.setDescripcion(categoria.getDescripcion());

            return categoriaRepository.save(categoriaExistence);
        }
        return null;
    }

    @Override
    public void eliminar(Long id){
        categoriaRepository.deleteById(id);
    }
}
