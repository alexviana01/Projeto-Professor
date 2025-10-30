package br.com.ebac.servico_usuarios.controllers;

import br.com.ebac.servico_usuarios.entities.Usuario;
import br.com.ebac.servico_usuarios.services.ServicoUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class ControllerUsuario {
    @Autowired
    private ServicoUsuario servicoUsuario;

    @GetMapping
    public List<Usuario> buscaUsuarios() {
        return servicoUsuario.listaTodosUsuarios();
    }

    @PostMapping
    public Usuario novoUsuario(@RequestBody Usuario usuario) {
        return servicoUsuario.novoUsuario(usuario);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscaUsuarioPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = servicoUsuario.findUsuarioById(id);
        return usuario.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
