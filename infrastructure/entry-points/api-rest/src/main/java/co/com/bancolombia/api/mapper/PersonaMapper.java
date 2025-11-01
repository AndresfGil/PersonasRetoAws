package co.com.bancolombia.api.mapper;

import co.com.bancolombia.api.dto.PersonaRequestDto;
import co.com.bancolombia.api.dto.PersonaResponseDto;
import co.com.bancolombia.model.persona.Persona;

public class PersonaMapper {

    private PersonaMapper() {
    }

    public static Persona toDomain(PersonaRequestDto requestDto) {
        return Persona.builder()
                .documento(requestDto.getDocumento())
                .nombre(requestDto.getNombre())
                .correo(requestDto.getCorreo())
                .build();
    }

    public static PersonaResponseDto toResponse(Persona persona) {
        return PersonaResponseDto.builder()
                .id(persona.getId())
                .documento(persona.getDocumento())
                .nombre(persona.getNombre())
                .correo(persona.getCorreo())
                .build();
    }
}

