package co.com.bancolombia.jpa;

import co.com.bancolombia.jpa.entity.PersonaEntity;
import co.com.bancolombia.jpa.helper.AdapterOperations;
import co.com.bancolombia.model.persona.Persona;
import co.com.bancolombia.model.persona.gateways.PersonaRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<Persona, PersonaEntity, Long, JPARepository>
        implements PersonaRepository {

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.mapBuilder(d, Persona.PersonaBuilder.class).build());
    }

    @Override
    public Persona guardarPersona(Persona persona) {
        return save(persona);
    }

    @Override
    public Persona consultarPersona(String documento) {
        Optional<PersonaEntity> entity = repository.findByDocumento(documento);
        return entity.map(this::toEntity).orElse(null);
    }

    @Override
    public Persona consultarPersonaPorId(Long id) {
        return findById(id);
    }
}
