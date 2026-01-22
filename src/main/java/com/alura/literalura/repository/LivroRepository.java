package com.alura.literalura.repository;

import com.alura.literalura.model.Idioma;
import com.alura.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findByIdioma(String idioma);

    // NOVO: Top 10 baixados
    List<Livro> findTop10ByOrderByNumeroDownloadsDesc();
    // Agora busca pelo tipo Enum
    List<Livro> findByIdioma(Idioma idioma);
}