package org.example.mini_projeto_musica.model;

import jakarta.persistence.*;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table (name = "StreamingMusical")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Preencha o nome da música")
    private String nome;

    @NotBlank(message = "Preencha o nome do artista/banda")
    private String artista;

    @NotBlank(message = "Preencha o gênero musical")
    private String genero;

    @NotNull(message = "Preencha a duração da música")
    private Double duracao;

    @NotNull(message = "Defina o ano de lançamento")
    private Integer anoLancamento;

    @NotBlank(message = "Preencha o token")
    @Column(unique = true)
    private String token;

    public Musica() {}
}
