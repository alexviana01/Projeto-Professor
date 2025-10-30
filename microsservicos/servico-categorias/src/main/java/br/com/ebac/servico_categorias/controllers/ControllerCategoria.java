package br.com.ebac.servico_categorias.controllers;

import br.com.ebac.servico_categorias.entities.CategoriaMeme;
import br.com.ebac.servico_categorias.services.ServicoCategoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/categorias")
public class ControllerCategoria {
    @Autowired
    private ServicoCategoria servicoCategoria;

    @GetMapping
    public List<CategoriaMeme> buscaCategorias() {
        return servicoCategoria.listaTodasCategorias();
    }

    @PostMapping
    public CategoriaMeme novaCategoria(@RequestBody CategoriaMeme categoriaMeme) {
        return servicoCategoria.novaCategoriaMeme(categoriaMeme);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaMeme> buscaCategoriaPorId(@PathVariable Long id) {
        Optional<CategoriaMeme> categoria = servicoCategoria.findCategoriaById(id);
        return categoria.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
