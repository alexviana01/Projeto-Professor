package br.com.ebac.servico_categorias.controllers;

import br.com.ebac.servico_categorias.entities.CategoriaMeme;
import br.com.ebac.servico_categorias.services.ServicoCategoriaMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaMemeController {
    @Autowired
    private ServicoCategoriaMeme servicoCategoriaMeme;

    @GetMapping
    public Iterable<CategoriaMeme> buscarTodas() {
        return servicoCategoriaMeme.buscarTodas();
    }

    @GetMapping("/{id}")
    public CategoriaMeme buscarPorId(@PathVariable Long id) {
        return servicoCategoriaMeme.buscarPorId(id);
    }

    @PostMapping
    public CategoriaMeme novaCategoria(@RequestBody CategoriaMeme categoriaMeme) {
        return servicoCategoriaMeme.novaCategoriaMeme(categoriaMeme);
    }
}
