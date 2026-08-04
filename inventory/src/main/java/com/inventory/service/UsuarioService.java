package com.inventory.service;

import java.util.List;
import com.inventory.model.Usuario;

public interface UsuarioService{
    List<Usuario> listar();

    Usuario guardar(Usuario usuario);

    Usuario buscarPorId(Long id);

    Usuario actualizar(Long id, Usuario usuario);

    void eliminar(Long id);

}