
package com.exemplo.sistema_filmes.controller;

import com.exemplo.sistema_filmes.model.Filme;
import com.exemplo.sistema_filmes.service.FilmeService;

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
@RequestMapping("/filmes")
@Tag(name = "Filmes", description = "Serviços de gerenciamento de filmes")
public class FilmeController {

    private final FilmeService filmeService;

    public FilmeController(FilmeService filmeService) {
        this.filmeService = filmeService;
    }

    @Operation(
        summary = "Listar filmes",
        description = "Retorna todos os filmes cadastrados no sistema. Não exige autenticação."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de filmes retornada com sucesso",
        content = @Content(
            mediaType = "application/json",
            array = @ArraySchema(
                schema = @Schema(implementation = Filme.class)
            )
        )
    )
    @GetMapping
    public List<Filme> listarFilmes() {
        return filmeService.listarFilmes();
    }

    @Operation(
        summary = "Buscar filme por ID",
        description = "Retorna um filme específico a partir do seu identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Filme encontrado",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Filme.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Filme não encontrado",
            content = @Content
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Filme> buscarFilme(
            @Parameter(description = "ID do filme", example = "1")
            @PathVariable Long id) {

        return filmeService.buscarFilme(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
        summary = "Cadastrar filme",
        description = "Cadastra um novo filme utilizando os dados enviados no corpo da requisição. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Filme cadastrado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Filme.class)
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
    public Filme cadastrarFilme(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Dados do filme que será cadastrado",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Filme.class)
                )
            )
            @Valid @RequestBody Filme filme) {

        return filmeService.cadastrarFilme(filme);
    }

    @Operation(
        summary = "Atualizar filme",
        description = "Atualiza os dados de um filme existente através do seu ID. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Filme atualizado com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Filme.class)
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
            description = "Filme não encontrado",
            content = @Content
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Filme> atualizarFilme(
            @Parameter(description = "ID do filme", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Novos dados do filme",
                required = true,
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Filme.class)
                )
            )
            @Valid @RequestBody Filme dados) {

        return filmeService.atualizarFilme(id, dados)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
        summary = "Excluir filme",
        description = "Remove um filme cadastrado através do seu ID. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Filme excluído com sucesso",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Filme não encontrado",
            content = @Content
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirFilme(
            @Parameter(description = "ID do filme", example = "1")
            @PathVariable Long id) {

        if (filmeService.excluirFilme(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @Operation(
        summary = "Adicionar ator ao filme",
        description = "Cria uma associação entre um filme e um ator já cadastrados. Exige autenticação.",
        security = @SecurityRequirement(name = "basicAuth")
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ator associado ao filme com sucesso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Filme.class)
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Usuário não autenticado",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Filme ou ator não encontrado",
            content = @Content
        )
    })
    @PostMapping("/{filmeId}/atores/{atorId}")
    public ResponseEntity<Filme> adicionarAtor(
            @Parameter(description = "ID do filme", example = "1")
            @PathVariable Long filmeId,

            @Parameter(description = "ID do ator", example = "2")
            @PathVariable Long atorId) {

        return filmeService.adicionarAtor(filmeId, atorId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
        summary = "Buscar filmes por gênero",
        description = "Retorna os filmes cadastrados que correspondem ao gênero informado."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de filmes retornada com sucesso",
        content = @Content(
            mediaType = "application/json",
            array = @ArraySchema(
                schema = @Schema(implementation = Filme.class)
            )
        )
    )
    @GetMapping("/genero/{genero}")
    public List<Filme> buscarPorGenero(
            @Parameter(description = "Gênero do filme", example = "Acao")
            @PathVariable String genero) {

        return filmeService.buscarPorGenero(genero);
    }

    @Operation(
        summary = "Buscar filmes por ano",
        description = "Retorna os filmes cadastrados que correspondem ao ano informado."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de filmes retornada com sucesso",
        content = @Content(
            mediaType = "application/json",
            array = @ArraySchema(
                schema = @Schema(implementation = Filme.class)
            )
        )
    )
    @GetMapping("/ano/{ano}")
    public List<Filme> buscarPorAno(
            @Parameter(description = "Ano do filme", example = "2024")
            @PathVariable int ano) {

        return filmeService.buscarPorAno(ano);
    }
}
