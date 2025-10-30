package br.com.ebac.servico_usuarios.services;

import br.com.ebac.servico_usuarios.entities.Usuario;
import br.com.ebac.servico_usuarios.repositories.RepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoUsuario {
    @Autowired
    private RepositorioUsuario repositorioUsuario;

    public Usuario novoUsuario(Usuario usuario) {
        return repositorioUsuario.save(usuario);
    }

    public List<Usuario> listaTodosUsuarios() {
        return repositorioUsuario.findAll();
    }

    public Optional<Usuario> findUsuarioById(Long id) {
        return repositorioUsuario.findById(id);
    }
}
