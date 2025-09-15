package io.github.baziotabeans.libraryapi.controller.mappers;


import io.github.baziotabeans.libraryapi.controller.dto.UsuarioDTO;
import io.github.baziotabeans.libraryapi.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);
}
