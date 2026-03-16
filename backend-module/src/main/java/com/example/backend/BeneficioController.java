package com.example.backend;

import com.example.backend.dto.TransferRequest;
import com.example.backend.exception.ApiError;
import com.example.backend.service.BeneficioService;
import com.example.backend.service.BeneficioTransferService;
import com.example.ejb.Beneficio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/beneficios")
public class BeneficioController {

    private final BeneficioService beneficioService;
    private final BeneficioTransferService beneficioTransferService;

    public BeneficioController(BeneficioService beneficioService, BeneficioTransferService beneficioTransferService) {
        this.beneficioService = beneficioService;
        this.beneficioTransferService = beneficioTransferService;
    }

    @GetMapping
    @Operation(summary = "Lista benefícios")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista retornada")
    })
    public List<Beneficio> list() {
        return beneficioService.list();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca benefício por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Benefício encontrado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Benefício não encontrado",
                    content = @Content(schema = @Schema(implementation = ApiError.class))
            )
    })
    public Beneficio getById(@PathVariable Long id) {
        return beneficioService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cria um benefício")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Benefício criado")
    })
    public Beneficio create(@RequestBody Beneficio beneficio) {
        return beneficioService.create(beneficio);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um benefício")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Benefício atualizado"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Benefício não encontrado",
                    content = @Content(schema = @Schema(implementation = ApiError.class))
            )
    })
    public Beneficio update(@PathVariable Long id, @RequestBody Beneficio beneficio) {
        return beneficioService.update(id, beneficio);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove um benefício")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Benefício removido"),
            @ApiResponse(
                    responseCode = "404",
                    description = "Benefício não encontrado",
                    content = @Content(schema = @Schema(implementation = ApiError.class))
            )
    })
    public void delete(@PathVariable Long id) {
        beneficioService.delete(id);
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Transfere valor entre dois benefícios")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Transferência executada"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Valor de transferência inválido",
                    content = @Content(schema = @Schema(implementation = ApiError.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Benefício não encontrado",
                    content = @Content(schema = @Schema(implementation = ApiError.class))
            ),
            @ApiResponse(
                    responseCode = "422",
                    description = "Saldo insuficiente",
                    content = @Content(schema = @Schema(implementation = ApiError.class))
            )
    })
    public void transfer(@RequestBody TransferRequest request) {
        beneficioTransferService.transfer(request);
    }
}
