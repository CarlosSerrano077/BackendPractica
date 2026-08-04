package com.inventory.service.impl;

import com.inventory.service.ProductoService;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.inventory.model.Producto;
import com.inventory.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<Producto> listar(){
        return productoRepository.findAll();
    }

    @Override
    public Producto guardar(Producto producto){
        return productoRepository.save(producto);
    }

    @Override 
    public Producto buscarPorId(Long id){
        return productoRepository.findById(id).orElse(null);
    }

    @Override 
    public Producto actualizar(Long id, Producto producto){
        Producto productoExistence = productoRepository.findById(id).orElse(null);

        if(productoExistence != null){

            productoExistence.setNombre(producto.getNombre());
            productoExistence.setDescripcion(producto.getDescripcion());
            productoExistence.setPrecio(producto.getPrecio());
            productoExistence.setStock(producto.getStock());

            return productoRepository.save(productoExistence);
        }
        return null;
    }

    @Override
    public void eliminar(Long id){
        productoRepository.deleteById(id);
    }
}
