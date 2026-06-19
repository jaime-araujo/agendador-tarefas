package com.javanauta.agendador_taredas.controller.business.mapper;

import com.javanauta.agendador_taredas.controller.business.dto.TarefasDTO;
import com.javanauta.agendador_taredas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    TarefasEntity paraTarefaEntity(TarefasDTO dto);

    TarefasDTO paraTarefaDTO(TarefasEntity entity);
}
