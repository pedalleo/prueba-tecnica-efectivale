package com.pedalleo.prueba_tecnica_efectivale.mapper;

import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ClienteResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.view.ClienteViewDto;
import com.pedalleo.prueba_tecnica_efectivale.model.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    // Gets Cliente entity and returns ClienteResponseDto
    ClienteResponseDto toResponseDto(Cliente cliente);

    // Gets Cliente entity and returns ClienteViewDto
    @Mapping(source = "clienteFechaCreacion", target = "clienteFechaCreacion")
    ClienteViewDto toViewDto(Cliente cliente);

    // Gets List of Clientes and returns list of ClienteViewDto
    List<ClienteViewDto> toViewDtoList(List<Cliente> clientes);

}
