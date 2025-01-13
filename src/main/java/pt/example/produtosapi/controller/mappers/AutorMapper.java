package pt.example.produtosapi.controller.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import pt.example.produtosapi.controller.dto.AutorDTO;
import pt.example.produtosapi.model.Autor;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AutorMapper {
	//@Mapping(source = "nome", target = "nome")
	Autor toEntity(AutorDTO dto);
	AutorDTO toDto(Autor autor);

}
