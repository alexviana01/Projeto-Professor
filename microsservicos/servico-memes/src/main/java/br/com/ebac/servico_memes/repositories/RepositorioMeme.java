package br.com.ebac.servico_memes.repositories;

import br.com.ebac.servico_memes.entities.Meme;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface RepositorioMeme extends JpaRepository<Meme, Long> {
    @Query("SELECT m FROM Meme m ORDER BY RAND()")
    List<Meme> findRandomMeme(Pageable pageable);
}
