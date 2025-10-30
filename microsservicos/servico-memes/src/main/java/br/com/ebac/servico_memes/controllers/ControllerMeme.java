package br.com.ebac.servico_memes.controllers;

import br.com.ebac.servico_memes.entities.Meme;
import br.com.ebac.servico_memes.services.ServicoMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/memes")
public class ControllerMeme {
    @Autowired
    private ServicoMeme servicoMeme;

    @GetMapping
    public List<Meme> buscaMemes() {
        return servicoMeme.listaTodosMemes();
    }

    @PostMapping
    public Meme novoMeme(@RequestBody Meme meme) {
        return servicoMeme.novoMeme(meme);
    }

    @GetMapping("/meme-do-dia")
    public ResponseEntity<Meme> getMemeDoDia() {
        Optional<Meme> meme = servicoMeme.getMemeDoDia();
        return meme.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
