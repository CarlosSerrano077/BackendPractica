package com.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
}