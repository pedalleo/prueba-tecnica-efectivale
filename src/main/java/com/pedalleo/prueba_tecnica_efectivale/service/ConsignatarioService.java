package com.pedalleo.prueba_tecnica_efectivale.service;

import com.pedalleo.prueba_tecnica_efectivale.mapper.ConsignatarioMapper;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.request.ConsignatarioRequestDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ConsignatarioResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.view.ConsignatarioViewDto;
import com.pedalleo.prueba_tecnica_efectivale.model.entity.Consignatario;
import com.pedalleo.prueba_tecnica_efectivale.repository.ConsignatarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsignatarioService {

    private final ConsignatarioRepository consignatarioRepository;

    private final ConsignatarioMapper consignatarioMapper;

    // Get List of Consignatario and maps it into ConsignatarioViewDto List
    public List<ConsignatarioViewDto> findLast5Consignatarios() {

        List<Consignatario> consignatarioList = consignatarioRepository.findLast5Consignatarios();

        return consignatarioMapper.toViewDtoList(consignatarioList);
    }

    // Pass ConsignatarioRequestDto into ConsignatarioRepository
    // and return a ConsignatarioResponseDto using the Consignatario object built
    @Transactional
    public ConsignatarioResponseDto addConsignatario(ConsignatarioRequestDto requestDto) {

        Integer consignatarioId = consignatarioRepository.addConsignatario(
                requestDto.getClienteId(),
                requestDto.getConsignatarioNombre().trim(),
                requestDto.getConsignatarioActivo()
        );

        Consignatario consignatario = Consignatario.builder()
                .clienteId(requestDto.getClienteId())
                .consignatarioId(consignatarioId)
                .consignatarioNombre(requestDto.getConsignatarioNombre().trim())
                .consignatarioActivo(requestDto.getConsignatarioActivo())
                .build();

        return consignatarioMapper.toResponseDto(consignatario);
    }

    // Update Consignatario using ConsignatarioRepository, then build Consginatario object
    // with the updated information and returns it
    @Transactional
    public ConsignatarioResponseDto updateConsignatario(Integer consignatarioId,
                                                        ConsignatarioRequestDto requestDto) {

        consignatarioRepository.updateConsignatario(
                requestDto.getClienteId(),
                consignatarioId,
                requestDto.getConsignatarioNombre().trim(),
                requestDto.getConsignatarioActivo()
        );

        Consignatario consignatario = Consignatario.builder()
                .clienteId(requestDto.getClienteId())
                .consignatarioId(consignatarioId)
                .consignatarioNombre(requestDto.getConsignatarioNombre().trim())
                .consignatarioActivo(requestDto.getConsignatarioActivo())
                .build();

        return consignatarioMapper.toResponseDto(consignatario);
    }


    @Transactional
    public ConsignatarioResponseDto reassignConsignatario(Integer clienteIdActual,
                                                          Integer consignatarioIdActual,
                                                          ConsignatarioRequestDto requestDto) {

        Integer nuevoConsignatarioId = consignatarioRepository.reassignConsignatario(
                clienteIdActual,
                consignatarioIdActual,
                requestDto.getClienteId(),
                requestDto.getConsignatarioNombre().trim(),
                requestDto.getConsignatarioActivo()
        );

        Consignatario consignatario = Consignatario.builder()
                .clienteId(requestDto.getClienteId())
                .consignatarioId(nuevoConsignatarioId)
                .consignatarioNombre(requestDto.getConsignatarioNombre().trim())
                .consignatarioActivo(requestDto.getConsignatarioActivo())
                .build();

        return consignatarioMapper.toResponseDto(consignatario);
    }

}