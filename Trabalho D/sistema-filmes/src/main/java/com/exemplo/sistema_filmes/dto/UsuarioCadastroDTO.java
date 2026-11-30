
package com.exemplo.sistema_filmes.dto;

import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados utilizados no cadastro e atualização de usuários")
public class UsuarioCadastroDTO {

    @NotBlank(message = "O nome e obrigatorio")
    @Schema(description = "Nome completo", example = "Joao Silva")
    private String nome;

    @NotBlank(message = "O login e obrigatorio")
    @Schema(description = "Login do usuário", example = "joao")
    private String login;

    @NotBlank(message = "A senha e obrigatoria")
    @Schema(
        description = "Senha do usuário",
        example = "SenhaExemplo123",
        format = "password",
        accessMode = Schema.AccessMode.WRITE_ONLY
    )
    private String senha;

    public UsuarioCadastroDTO() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
