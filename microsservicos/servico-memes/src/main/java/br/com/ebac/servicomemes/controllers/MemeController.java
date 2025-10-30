package br.com.ebac.servicomemes.controllers;

import br.com.ebac.servicomemes.entities.Meme;
import br.com.ebac.servicomemes.services.ServicoMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/memes")
public class MemeController {
    @Autowired
    private ServicoMeme servicoMeme;

    @GetMapping
    public Iterable<Meme> buscarTodos() {
        return servicoMeme.buscarTodos();
    }

    @GetMapping("/{id}")
    public Meme buscarPorId(@PathVariable Long id) {
        return servicoMeme.buscarPorId(id);
    }

    @PostMapping
    public Meme novoMeme(@RequestBody Meme meme) {
        return servicoMeme.novoMeme(meme);
    }

    @GetMapping("/meme-do-dia")
    public Meme buscaMemeDoDia() {
        return servicoMeme.findMemeDoDia();
    }
}
