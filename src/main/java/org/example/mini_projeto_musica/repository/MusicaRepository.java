package org.example.mini_projeto_musica.repository;

import org.example.mini_projeto_musica.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    List<Musica> findByNomeContainingIgnoreCase(String nome);

}
