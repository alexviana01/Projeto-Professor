package br.com.ebac.memelandia.services;

import br.com.ebac.memelandia.entities.CategoriaMeme;
import br.com.ebac.memelandia.repositories.CategoriaMemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ServicoCategoriaMeme {
    @Autowired
    private CategoriaMemeRepository repositorioCategoriaMeme;

    @Value("${servico.usuarios.url}")
    private String usuariosUrl;

    public CategoriaMeme novaCategoriaMeme(CategoriaMeme categoriaMeme) {
        final String uri = usuariosUrl + "/usuarios/" + categoriaMeme.getUsuarioId();
        RestTemplate restTemplate = new RestTemplate();
        try {
            restTemplate.getForObject(uri, Object.class);
        } catch (Exception e) {
            // Handle case where user is not found
            // For simplicity, we'll throw an exception, but you might want a more robust error handling strategy.
            throw new IllegalArgumentException("Usuário com ID " + categoriaMeme.getUsuarioId() + " não encontrado.");
        }

        return repositorioCategoriaMeme.save(categoriaMeme);
    }

    public Iterable<CategoriaMeme> buscarTodas() {
        return repositorioCategoriaMeme.findAll();
    }

    public CategoriaMeme buscarPorId(Long id) {
        return repositorioCategoriaMeme.findById(id).orElse(null);
    }
}
