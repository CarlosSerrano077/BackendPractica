package com.inventory.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.model.Usuario;
import com.inventory.repository.UsuarioRepository;
import com.inventory.service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService{
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> listar(){
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario guardar(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario buscarPorId(Long id){
        
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public Usuario actualizar(Long id, Usuario usuario){

        Usuario usuarioExistence = usuarioRepository.findById(id).orElse(null);

        if(usuarioExistence != null){

            usuarioExistence.setNombre(usuario.getNombre());
            usuarioExistence.setCorreo(usuario.getCorreo());
            usuarioExistence.setPassword(usuario.getPassword());

            return usuarioRepository.save(usuarioExistence);
        }

        return null;
    }

    @Override
    public void eliminar(Long id){
        usuarioRepository.deleteById(id);
    }
}
