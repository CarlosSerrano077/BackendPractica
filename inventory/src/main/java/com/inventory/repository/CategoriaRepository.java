package com.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.model.Categoria;


public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
    
}
