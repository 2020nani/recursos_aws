package com.example.handler;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class UsuarioService {

    @Transactional
    public void salvar(UsuarioRequest usuarioRequest, Endereco endereco, String s3Url) {

        usuarioRequest.toEntity(endereco.getLogradouro(), s3Url).persist();
    }

    public List<Usuario> listar() {
        return Usuario.listAll();
    }
}

