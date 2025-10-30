package br.com.ebac.servico_categorias.repositories;

import br.com.ebac.servico_categorias.entities.CategoriaMeme;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioCategoriaMeme extends JpaRepository<CategoriaMeme, Long> {
}
