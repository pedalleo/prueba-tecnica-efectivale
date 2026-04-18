package com.pedalleo.prueba_tecnica_efectivale.mapper;

import com.pedalleo.prueba_tecnica_efectivale.model.dto.response.ConsignatarioResponseDto;
import com.pedalleo.prueba_tecnica_efectivale.model.dto.view.ConsignatarioViewDto;
import com.pedalleo.prueba_tecnica_efectivale.model.entity.Consignatario;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ConsignatarioMapper {

    ConsignatarioResponseDto toResponseDto(Consignatario consignatario);

    ConsignatarioViewDto toViewDto(Consignatario consignatario);

    List<ConsignatarioViewDto> toViewDtoList(List<Consignatario> consignatarios);

}
