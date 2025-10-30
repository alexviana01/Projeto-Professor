package br.com.ebac.memelandia.services;

import br.com.ebac.memelandia.entities.Meme;
import br.com.ebac.memelandia.repositories.MemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ServicoMeme {
    @Autowired
    private MemeRepository repositorioMeme;

    @Value("${servico.usuarios.url}")
    private String usuariosUrl;

    @Value("${servico.categorias.url}")
    private String categoriasUrl;

    public Meme novoMeme(Meme meme) {
        final String uriUsuario = usuariosUrl + "/usuarios/" + meme.getUsuarioId();
        final String uriCategoria = categoriasUrl + "/categorias/" + meme.getCategoriaMemeId();
        RestTemplate restTemplate = new RestTemplate();

        try {
            restTemplate.getForObject(uriUsuario, Object.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Usuário com ID " + meme.getUsuarioId() + " não encontrado.");
        }

        try {
            restTemplate.getForObject(uriCategoria, Object.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Categoria com ID " + meme.getCategoriaMemeId() + " não encontrada.");
        }

        return repositorioMeme.save(meme);
    }

    public Iterable<Meme> buscarTodos() {
        return repositorioMeme.findAll();
    }

    public Meme buscarPorId(Long id) {
        return repositorioMeme.findById(id).orElse(null);
    }
}
