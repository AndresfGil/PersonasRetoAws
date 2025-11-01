package co.com.bancolombia.model.persona.gateways;

import co.com.bancolombia.model.persona.Persona;

public interface PersonaRepository {

    Persona guardarPersona(Persona persona);
    Persona consultarPersona(String documento);
    Persona consultarPersonaPorId(Long id);
}
