
package com.exemplo.sistema_filmes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Schema(description = "Representa um ator cadastrado no sistema")
public class Ator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
        description = "Identificador do ator",
        example = "1",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @NotBlank(message = "O nome do ator e obrigatorio")
    @Schema(
        description = "Nome completo do ator",
        example = "Matthew McConaughey"
    )
    private String nome;

    @NotBlank(message = "A nacionalidade e obrigatoria")
    @Schema(
        description = "Nacionalidade do ator",
        example = "Americana"
    )
    private String nacionalidade;

    public Ator() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
}
