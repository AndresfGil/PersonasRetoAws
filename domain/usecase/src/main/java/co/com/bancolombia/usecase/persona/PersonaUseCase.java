package co.com.bancolombia.usecase.persona;

import co.com.bancolombia.model.persona.Persona;
import co.com.bancolombia.model.persona.gateways.PersonaRepository;
import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
public class PersonaUseCase {

    private final PersonaRepository personaRepository;

    public Persona guardarPersona(Persona persona){
        return personaRepository.guardarPersona(persona);
    }

    public Persona consultarPersona(String documento){
        return personaRepository.consultarPersona(documento);
    }

    public Persona consultarPersonaPorId(Long id){
        return personaRepository.consultarPersonaPorId(id);
    }
}
