
package com.exemplo.sistema_filmes.controller;

import com.exemplo.sistema_filmes.model.Ator;
import com.exemplo.sistema_filmes.service.AtorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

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
@RequestMapping("/atores")
@Tag(name = "Atores", description = "Serviços de gerenciamento de atores")
public class AtorController {

    private final AtorService atorService;

    public AtorController(AtorService atorService) {
        this.atorService = atorService;
    }

    @Operation(
        summary = "Listar atores",
        description = "Retorna todos os atores cadastrados no sistema. Não exige autenticação."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de atores retornada com sucesso",
        content = @Content(
            mediaType = "application/json",
            array = @ArraySchema(
                schema = @Schema(implementation = Ator.class)
            )
        )
    )
    @GetMapping
    public List<Ator> listarAtores() {
        return atorService.listarAtores();
    }

    @Operation(
        summary = "Buscar ator por ID",
        description = "Retorna um ator específico através do seu identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ator encontrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Ator.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ator não encontrado",
            content = @Content
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Ator> buscarAtor(
            @Parameter(description = "ID do ator", example = "1")
            @PathVariable Long id) {

        return atorService.buscarAtor(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
        summary = "Cadastrar ator",
        description = "Cadastra um novo ator utilizando os dados enviados no corpo da requisição. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ator cadastrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Ator.class)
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
        )
    })
    @PostMapping
    public Ator cadastrarAtor(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Dados do ator que será cadastrado",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Ator.class)
                )
            )
            @Valid @RequestBody Ator ator) {

        return atorService.cadastrarAtor(ator);
    }

    @Operation(
        summary = "Atualizar ator",
        description = "Atualiza os dados de um ator existente através do seu ID. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ator atualizado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Ator.class)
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
            responseCode = "404",
            description = "Ator não encontrado",
            content = @Content
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Ator> atualizarAtor(
            @Parameter(description = "ID do ator", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Novos dados do ator",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Ator.class)
                )
            )
            @Valid @RequestBody Ator dados) {

        return atorService.atualizarAtor(id, dados)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
        summary = "Excluir ator",
        description = "Remove um ator cadastrado através do seu ID. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Ator excluído com sucesso",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ator não encontrado",
            content = @Content
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirAtor(
            @Parameter(description = "ID do ator", example = "1")
            @PathVariable Long id) {

        if (atorService.excluirAtor(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @Operation(
        summary = "Buscar atores por nome",
        description = "Retorna os atores cadastrados que correspondem ao nome informado."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de atores retornada com sucesso",
        content = @Content(
            mediaType = "application/json",
            array = @ArraySchema(
                schema = @Schema(implementation = Ator.class)
            )
        )
    )
    @GetMapping("/nome/{nome}")
    public List<Ator> buscarPorNome(
            @Parameter(
                description = "Nome do ator",
                example = "Tom Hanks"
            )
            @PathVariable String nome) {

        return atorService.buscarPorNome(nome);
    }

    @Operation(
        summary = "Buscar atores por nacionalidade",
        description = "Retorna os atores cadastrados que correspondem à nacionalidade informada."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de atores retornada com sucesso",
        content = @Content(
            mediaType = "application/json",
            array = @ArraySchema(
                schema = @Schema(implementation = Ator.class)
            )
        )
    )
    @GetMapping("/nacionalidade/{nacionalidade}")
    public List<Ator> buscarPorNacionalidade(
            @Parameter(
                description = "Nacionalidade do ator",
                example = "Brasileira"
            )
            @PathVariable String nacionalidade) {

        return atorService.buscarPorNacionalidade(nacionalidade);
    }
}
