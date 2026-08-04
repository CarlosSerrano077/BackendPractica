package com.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    
}