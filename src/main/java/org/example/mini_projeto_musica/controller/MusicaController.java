package org.example.mini_projeto_musica.controller;


import jakarta.validation.Valid;
import org.example.mini_projeto_musica.model.Musica;
import org.example.mini_projeto_musica.repository.MusicaRepository;
import org.example.mini_projeto_musica.service.MusicaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/streaming")
public class MusicaController {

    private final MusicaService service;

    public MusicaController(MusicaService Service) {
        this.service = Service;
    }

    @GetMapping
    public List<Musica> listar() {
        return service.listar();
    }

    @PostMapping
    public Musica salvar(@RequestBody @Valid Musica musica) {
        return service.salvar(musica);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @GetMapping("/{id}")
    public Musica buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public List<Musica> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }

    @PutMapping("/{id}")
    public Musica atualizar(@RequestBody Musica musica, @PathVariable @Valid Long id) {
        return service.atualizar(id, musica);
    }
}





