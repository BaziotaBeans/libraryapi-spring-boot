package io.github.baziotabeans.libraryapi.controller.mappers;


import io.github.baziotabeans.libraryapi.controller.dto.AutorDTO;
import io.github.baziotabeans.libraryapi.model.Autor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    @Mapping(source = "nome", target = "nome")
    Autor toEntity(AutorDTO dto);

    AutorDTO toDTO(Autor autor);
}
