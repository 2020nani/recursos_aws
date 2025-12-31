package com.example.handler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class UsuarioService {

    @Transactional
    public void salvar(Usuario usuario) {
        usuario.persist();
    }

    public List<Usuario> listar() {
        return Usuario.listAll();
    }
}

