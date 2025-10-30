package br.com.ebac.servico_usuarios.services;

import br.com.ebac.servico_usuarios.entities.Usuario;
import br.com.ebac.servico_usuarios.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicoUsuario {

    @Autowired
    private UsuarioRepository repository;

    public Iterable<Usuario> buscaTodos() {
        return repository.findAll();
    }

    public Usuario buscaPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Usuario novoUsuario(Usuario usuario) {
        return repository.save(usuario);
    }
}
