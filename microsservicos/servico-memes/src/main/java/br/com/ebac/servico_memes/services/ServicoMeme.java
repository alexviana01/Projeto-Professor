package br.com.ebac.servico_memes.services;

import br.com.ebac.servico_memes.entities.Meme;
import br.com.ebac.servico_memes.repositories.RepositorioMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoMeme {
    @Autowired
    private RepositorioMeme repositorioMeme;

    @Autowired
    private RestTemplate restTemplate;

    public Meme novoMeme(Meme meme) {
        // Valida a existência do usuário
        String urlUsuario = "http://localhost:8081/usuarios/" + meme.getIdUsuario();
        try {
            ResponseEntity<Object> responseUsuario = restTemplate.getForEntity(urlUsuario, Object.class);
            if (responseUsuario.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Usuário não encontrado com o ID: " + meme.getIdUsuario());
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao validar usuário: " + e.getMessage());
        }

        // Valida a existência da categoria
        String urlCategoria = "http://localhost:8082/categorias/" + meme.getIdCategoria();
        try {
            ResponseEntity<Object> responseCategoria = restTemplate.getForEntity(urlCategoria, Object.class);
            if (responseCategoria.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Categoria não encontrada com o ID: " + meme.getIdCategoria());
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao validar categoria: " + e.getMessage());
        }

        return repositorioMeme.save(meme);
    }

    public List<Meme> listaTodosMemes() {
        return repositorioMeme.findAll();
    }

    public Optional<Meme> getMemeDoDia() {
        List<Meme> memes = repositorioMeme.findRandomMeme(Pageable.ofSize(1));
        if (memes != null && !memes.isEmpty()) {
            return Optional.of(memes.get(0));
        }
        return Optional.empty();
    }
}
