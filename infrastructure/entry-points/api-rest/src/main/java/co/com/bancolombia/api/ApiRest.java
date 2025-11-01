package co.com.bancolombia.api;

import co.com.bancolombia.api.dto.PersonaRequestDto;
import co.com.bancolombia.api.dto.PersonaResponseDto;
import co.com.bancolombia.api.mapper.PersonaMapper;
import co.com.bancolombia.model.persona.Persona;
import co.com.bancolombia.usecase.persona.PersonaUseCase;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class ApiRest {

    private final PersonaUseCase personaUseCase;

    @PostMapping(path = "/persona", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PersonaResponseDto> crearPersona(
            @Valid @RequestBody PersonaRequestDto requestDto) {
        
        Persona persona = PersonaMapper.toDomain(requestDto);
        Persona personaGuardada = personaUseCase.guardarPersona(persona);
        PersonaResponseDto response = PersonaMapper.toResponse(personaGuardada);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping(path = "/persona/{id}")
    public ResponseEntity<PersonaResponseDto> consultarPersonaPorId(
            @PathVariable("id") Long id) {

        Persona persona = personaUseCase.consultarPersonaPorId(id);
        
        if (persona == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
        PersonaResponseDto response = PersonaMapper.toResponse(persona);
        return ResponseEntity.ok(response);
    }
}
