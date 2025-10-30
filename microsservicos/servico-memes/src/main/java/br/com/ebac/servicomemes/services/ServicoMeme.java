package br.com.ebac.servicomemes.services;

import br.com.ebac.servicomemes.entities.Meme;
import br.com.ebac.servicomemes.repositories.MemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ServicoMeme {
    @Autowired
    private MemeRepository repositorioMeme;

    public Meme novoMeme(Meme meme) {
        final String uriUsuario = "http://localhost:8081/usuarios/" + meme.getIdUsuario();
        final String uriCategoria = "http://localhost:8082/categorias/" + meme.getIdCategoria();
        RestTemplate restTemplate = new RestTemplate();

        try {
            restTemplate.getForObject(uriUsuario, Object.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Usuário com ID " + meme.getIdUsuario() + " não encontrado.");
        }

        try {
            restTemplate.getForObject(uriCategoria, Object.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Categoria com ID " + meme.getIdCategoria() + " não encontrada.");
        }

        return repositorioMeme.save(meme);
    }

    public Iterable<Meme> buscarTodos() {
        return repositorioMeme.findAll();
    }

    public Meme buscarPorId(Long id) {
        return repositorioMeme.findById(id).orElse(null);
    }

    public Meme findMemeDoDia() {
        List<Meme> memes = repositorioMeme.findRandomMeme(PageRequest.of(0, 1));
        return memes.isEmpty() ? null : memes.get(0);
    }
}
