package org.example.mini_projeto_musica.service;

import org.example.mini_projeto_musica.model.Musica;
import org.example.mini_projeto_musica.repository.MusicaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MusicaService {

    private final MusicaRepository musicaRepository;

    public MusicaService(MusicaRepository musicaRepository) {
        this.musicaRepository = musicaRepository;
    }
    public List<Musica> listar() {
    return musicaRepository.findAll();
    }

    public Musica salvar(Musica musica) {
        return musicaRepository.save(musica);
    }

    public void excluir(Long id) {
       musicaRepository.deleteById(id);
    }

    public Musica buscarPorId(Long id) {
        return musicaRepository.findById(id).orElseThrow(() -> new RuntimeException("Musica não encontrada"));
    }

    public List<Musica>buscarPorNome(String nome) {
        return musicaRepository.findByNomeContainingIgnoreCase(nome);
    }

    public Musica atualizar(Long id, Musica musica) {
        buscarPorId(id);
        musica.setId(id);
        return musicaRepository.save(musica);
    }
}
