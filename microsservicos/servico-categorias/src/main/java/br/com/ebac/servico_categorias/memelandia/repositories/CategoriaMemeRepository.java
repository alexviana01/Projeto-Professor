package br.com.ebac.memelandia.repositories;

import br.com.ebac.memelandia.entities.CategoriaMeme;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaMemeRepository extends CrudRepository<CategoriaMeme, Long> {
}
