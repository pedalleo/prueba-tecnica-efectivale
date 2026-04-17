package com.pedalleo.prueba_tecnica_efectivale.service;

import com.pedalleo.prueba_tecnica_efectivale.mapper.ClienteMapper;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.request.ClienteRequestDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ClienteResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.view.ClienteViewDto;
import com.pedalleo.prueba_tecnica_efectivale.model.entity.Cliente;
import com.pedalleo.prueba_tecnica_efectivale.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    private final ClienteMapper clienteMapper;

    // Gets List of Clientes and maps it into ViewDtoList
    public List<ClienteViewDto> findLast5Clientes() {

        List<Cliente> clienteList = clienteRepository.findLast5Clientes();

        return clienteMapper.toViewDtoList(clienteList);
    }

    // Saves ClienteRequestDto into ClienteRepository
    // and returns a ClienteResponseDto using the Cliente object built before
    @Transactional
    public ClienteResponseDto addCliente(ClienteRequestDto requestDto) {

        // Set Cliente into clienteRepository
        Integer clienteId = clienteRepository.addCliente(
                requestDto.getClienteNombre().trim(), // Return Cliente Name with whitespaces removed
                requestDto.getClienteActivo()
        );

        Cliente cliente = Cliente.builder()
                .clienteId(clienteId)
                .clienteNombre(requestDto.getClienteNombre().trim())
                .clienteActivo(requestDto.getClienteActivo())
                .build();

        return clienteMapper.toResponseDto(cliente);
    }

    // Update Cliente using ClienteRepository, then build Cliente object
    // and returns it
    @Transactional
    public ClienteResponseDto updateCliente(Integer clienteId, ClienteRequestDto requestDto) {

        clienteRepository.updateCliente(
                clienteId,
                requestDto.getClienteNombre().trim(),
                requestDto.getClienteActivo()
        );

        Cliente cliente = Cliente.builder()
                .clienteId(clienteId)
                .clienteNombre(requestDto.getClienteNombre().trim())
                .clienteActivo(requestDto.getClienteActivo())
                .build();

        return clienteMapper.toResponseDto(cliente);
    }

}