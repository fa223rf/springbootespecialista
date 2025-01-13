package pt.example.produtosapi.controller.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.springframework.beans.factory.annotation.Autowired;

import pt.example.produtosapi.controller.dto.RegistoLivroDTO;
import pt.example.produtosapi.controller.dto.ResultadoPesquisaLivroDTO;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.repository.AutorRepository;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {AutorMapper.class})
public abstract class LivroMapper {

	@Autowired
	AutorRepository autorRep;
	
	@Mapping(target = "autor", expression = "java(autorRep.findById(dto.idAutor()).orElse(null))")
	public abstract Livro toEntity(RegistoLivroDTO dto);
	
	public abstract ResultadoPesquisaLivroDTO toDto(Livro livro);
}
