package br.com.ebac.servico_usuarios.repositories;

import br.com.ebac.servico_usuarios.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioUsuario extends JpaRepository<Usuario, Long> {
}
