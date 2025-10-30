package br.com.ebac.servico_categorias.services;

import br.com.ebac.servico_categorias.entities.CategoriaMeme;
import br.com.ebac.servico_categorias.repositories.CategoriaMemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ServicoCategoriaMeme {
    @Autowired
    private CategoriaMemeRepository repositorioCategoriaMeme;

    public CategoriaMeme novaCategoriaMeme(CategoriaMeme categoriaMeme) {
        // NOTE: In a real-world scenario, you would use a service discovery mechanism (e.g., Eureka, Consul)
        // instead of a hardcoded URL. For this example, we'll assume the user service is running on port 8081.
        final String uri = "http://localhost:8081/usuarios/" + categoriaMeme.getIdUsuario();
        RestTemplate restTemplate = new RestTemplate();
        try {
            restTemplate.getForObject(uri, Object.class);
        } catch (Exception e) {
            // Handle case where user is not found
            // For simplicity, we'll throw an exception, but you might want a more robust error handling strategy.
            throw new IllegalArgumentException("Usuário com ID " + categoriaMeme.getIdUsuario() + " não encontrado.");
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
