
package com.exemplo.sistema_filmes.controller;

import com.exemplo.sistema_filmes.dto.UsuarioCadastroDTO;
import com.exemplo.sistema_filmes.dto.UsuarioRespostaDTO;
import com.exemplo.sistema_filmes.service.UsuarioService;

import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/usuarios")
@Tag(
    name = "Usuários",
    description = "Serviços de gerenciamento de usuários. Acesso exclusivo para administradores."
)
@SecurityRequirement(name = "basicAuth")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Operation(
        summary = "Cadastrar usuário",
        description = "Cadastra um novo usuário no sistema. Somente administradores podem realizar esta operação."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Usuário cadastrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    implementation = UsuarioRespostaDTO.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Acesso negado. Necessário perfil ADMIN",
            content = @Content
        )
    })
    @PostMapping
    public ResponseEntity<UsuarioRespostaDTO> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Dados necessários para cadastrar um usuário",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                        implementation = UsuarioCadastroDTO.class
                    )
                )
            )
            @Valid @RequestBody UsuarioCadastroDTO dados) {

        UsuarioRespostaDTO usuario =
                usuarioService.cadastrarUsuario(dados);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuario);
    }

    @Operation(
        summary = "Listar usuários",
        description = "Retorna todos os usuários cadastrados no sistema, sem apresentar suas senhas. Acesso exclusivo para administradores."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista de usuários retornada com sucesso",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(
                        implementation = UsuarioRespostaDTO.class
                    )
                )
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Acesso negado. Necessário perfil ADMIN",
            content = @Content
        )
    })
    @GetMapping
    public ResponseEntity<List<UsuarioRespostaDTO>> listar() {

        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @Operation(
        summary = "Buscar usuário por ID",
        description = "Retorna os dados de um usuário específico através do seu identificador. Acesso exclusivo para administradores."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Usuário encontrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    implementation = UsuarioRespostaDTO.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Acesso negado. Necessário perfil ADMIN",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuário não encontrado",
            content = @Content
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioRespostaDTO> buscarPorId(
            @Parameter(description = "ID do usuário", example = "1")
            @PathVariable Long id) {

        UsuarioRespostaDTO usuario =
                usuarioService.buscarPorId(id);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }

    @Operation(
        summary = "Atualizar usuário",
        description = "Atualiza os dados de um usuário existente através do seu ID. Acesso exclusivo para administradores."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Usuário atualizado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(
                    implementation = UsuarioRespostaDTO.class
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Acesso negado. Necessário perfil ADMIN",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuário não encontrado",
            content = @Content
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioRespostaDTO> atualizar(
            @Parameter(description = "ID do usuário", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Novos dados do usuário",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                        implementation = UsuarioCadastroDTO.class
                    )
                )
            )
            @Valid @RequestBody UsuarioCadastroDTO dados) {

        UsuarioRespostaDTO usuario =
                usuarioService.atualizarUsuario(id, dados);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }

    @Operation(
        summary = "Excluir usuário",
        description = "Remove um usuário cadastrado através do seu ID. Acesso exclusivo para administradores."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Usuário excluído com sucesso",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Acesso negado. Necessário perfil ADMIN",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuário não encontrado",
            content = @Content
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @Parameter(description = "ID do usuário", example = "1")
            @PathVariable Long id) {

        boolean excluido = usuarioService.excluirUsuario(id);

        if (!excluido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
