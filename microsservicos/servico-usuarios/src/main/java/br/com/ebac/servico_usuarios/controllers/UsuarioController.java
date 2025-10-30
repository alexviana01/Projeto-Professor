package br.com.ebac.servico_usuarios.controllers;

import br.com.ebac.servico_usuarios.entities.Usuario;
import br.com.ebac.servico_usuarios.services.ServicoUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private ServicoUsuario servicoUsuario;

    @GetMapping
    public Iterable<Usuario> buscarTodos() {
        return servicoUsuario.buscaTodos();
    }

    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Long id) {
        return servicoUsuario.buscaPorId(id);
    }

    @PostMapping
    public Usuario novoUsuario(@RequestBody Usuario usuario) {
        return servicoUsuario.novoUsuario(usuario);
    }
}
