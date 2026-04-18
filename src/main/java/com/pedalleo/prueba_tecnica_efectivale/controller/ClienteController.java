package com.pedalleo.prueba_tecnica_efectivale.controller;

import com.pedalleo.prueba_tecnica_efectivale.model.dto.request.ClienteRequestDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ApiResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ClienteResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.view.ClienteViewDto;
import com.pedalleo.prueba_tecnica_efectivale.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/clientes")
@RequiredArgsConstructor
@Validated // Performs validations set into the controller
public class ClienteController {

    private final ClienteService clienteService;


    @GetMapping
    public ResponseEntity< ApiResponseDto< List<ClienteViewDto> > > findLast5Clientes() {

        List<ClienteViewDto> clientes = clienteService.findLast5Clientes();

        // Build response
        ApiResponseDto<List<ClienteViewDto>> response = ApiResponseDto.<List<ClienteViewDto>>builder()
                .success(true)
                .message("Clientes obtenidos correctamente.")
                .data(clientes)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity< ApiResponseDto<ClienteResponseDto> > addCliente(
            @Valid @RequestBody ClienteRequestDto clienteRequestDto) {

        ClienteResponseDto clienteCreated = clienteService.addCliente(clienteRequestDto);

        // Build response
        ApiResponseDto<ClienteResponseDto> response = ApiResponseDto.<ClienteResponseDto>builder()
                .success(true)
                .message("Cliente agregado correctamente.")
                .data(clienteCreated)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{clienteId}")
    public ResponseEntity<ApiResponseDto<ClienteResponseDto>> updateCliente(
            @PathVariable Integer clienteId,
            @Valid @RequestBody ClienteRequestDto requestDto) {

        ClienteResponseDto clienteActualizado = clienteService.updateCliente(clienteId, requestDto);

        // Build response
        ApiResponseDto<ClienteResponseDto> response = ApiResponseDto.<ClienteResponseDto>builder()
                .success(true)
                .message("Cliente actualizado correctamente.")
                .data(clienteActualizado)
                .build();

        return ResponseEntity.ok(response);
    }

}
