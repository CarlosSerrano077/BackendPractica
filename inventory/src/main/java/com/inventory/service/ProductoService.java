package com.inventory.service;

import java.util.List;
import com.inventory.model.Producto;

public interface ProductoService{
    List<Producto> listar();

    Producto guardar(Producto producto);

    Producto buscarPorId(Long id);

    Producto actualizar(Long id, Producto producto);

    void eliminar(Long id);

}