package com.pedalleo.prueba_tecnica_efectivale.controller;

import com.pedalleo.prueba_tecnica_efectivale.model.dto.request.ConsignatarioRequestDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ApiResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ConsignatarioResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.view.ConsignatarioViewDto;
import com.pedalleo.prueba_tecnica_efectivale.service.ConsignatarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/consignatarios")
@RequiredArgsConstructor
@Validated
public class ConsignatarioController {

    private final ConsignatarioService consignatarioService;

    @GetMapping
    public ResponseEntity<ApiResponseDto<List<ConsignatarioViewDto>>> findLast5Consignatarios() {

        List<ConsignatarioViewDto> consignatarios = consignatarioService.findLast5Consignatarios();

        // Build response
        ApiResponseDto<List<ConsignatarioViewDto>> response = ApiResponseDto.<List<ConsignatarioViewDto>>builder()
                .success(true)
                .message("Consignatarios obtenidos correctamente.")
                .data(consignatarios)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponseDto<ConsignatarioResponseDto>> addConsignatario(
            @Valid @RequestBody ConsignatarioRequestDto requestDto) {

        ConsignatarioResponseDto consignatarioCreated = consignatarioService.addConsignatario(requestDto);

        // Build response
        ApiResponseDto<ConsignatarioResponseDto> response = ApiResponseDto.<ConsignatarioResponseDto>builder()
                .success(true)
                .message("Consignatario agregado correctamente.")
                .data(consignatarioCreated)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{consignatarioId}")
    public ResponseEntity<ApiResponseDto<ConsignatarioResponseDto>> updateConsignatario(
            @PathVariable Integer consignatarioId,
            @Valid @RequestBody ConsignatarioRequestDto requestDto) {

        ConsignatarioResponseDto consignatarioUpdated =
                consignatarioService.updateConsignatario(consignatarioId, requestDto);

        // Build response
        ApiResponseDto<ConsignatarioResponseDto> response = ApiResponseDto.<ConsignatarioResponseDto>builder()
                .success(true)
                .message("Consignatario actualizado correctamente.")
                .data(consignatarioUpdated)
                .build();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{consignatarioId}/reasignar/{clienteIdActual}")
    public ResponseEntity<ApiResponseDto<ConsignatarioResponseDto>> reassignConsignatario(
            @PathVariable Integer consignatarioId,
            @PathVariable Integer clienteIdActual,
            @Valid @RequestBody ConsignatarioRequestDto requestDto) {

        ConsignatarioResponseDto consignatarioUpdated =
                consignatarioService.reassignConsignatario(clienteIdActual, consignatarioId, requestDto);

        ApiResponseDto<ConsignatarioResponseDto> response = ApiResponseDto.<ConsignatarioResponseDto>builder()
                .success(true)
                .message("Consignatario reasignado correctamente.")
                .data(consignatarioUpdated)
                .build();

        return ResponseEntity.ok(response);
    }

}
