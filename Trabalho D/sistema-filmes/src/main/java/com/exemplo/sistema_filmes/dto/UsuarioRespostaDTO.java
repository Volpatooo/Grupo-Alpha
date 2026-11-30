
package com.exemplo.sistema_filmes.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornados nas operações de usuários, sem exposição da senha")
public class UsuarioRespostaDTO {

    @Schema(description = "Identificador do usuário", example = "1")
    private Long id;

    @Schema(description = "Nome completo", example = "Joao Silva")
    private String nome;

    @Schema(description = "Login do usuário", example = "joao")
    private String login;

    public UsuarioRespostaDTO(Long id, String nome, String login) {
        this.id = id;
        this.nome = nome;
        this.login = login;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }
}
