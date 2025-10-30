package br.com.ebac.servico_categorias.services;

import br.com.ebac.servico_categorias.entities.CategoriaMeme;
import br.com.ebac.servico_categorias.repositories.RepositorioCategoriaMeme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicoCategoria {
    @Autowired
    private RepositorioCategoriaMeme repositorioCategoriaMeme;

    public CategoriaMeme novaCategoriaMeme(CategoriaMeme categoriaMeme) {
        return repositorioCategoriaMeme.save(categoriaMeme);
    }

    public List<CategoriaMeme> listaTodasCategorias() {
        return repositorioCategoriaMeme.findAll();
    }

    public Optional<CategoriaMeme> findCategoriaById(Long id) {
        return repositorioCategoriaMeme.findById(id);
    }
}
