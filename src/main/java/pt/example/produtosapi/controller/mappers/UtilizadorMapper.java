package pt.example.produtosapi.controller.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import pt.example.produtosapi.controller.dto.UtilizadorDTO;
import pt.example.produtosapi.model.Utilizador;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UtilizadorMapper {
	Utilizador toEntity(UtilizadorDTO dto);
	UtilizadorDTO toDto(Utilizador user);
}
