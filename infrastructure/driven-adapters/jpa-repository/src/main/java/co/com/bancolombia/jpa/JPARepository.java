package co.com.bancolombia.jpa;

import co.com.bancolombia.jpa.entity.PersonaEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.util.Optional;

public interface JPARepository extends CrudRepository<PersonaEntity, Long>, QueryByExampleExecutor<PersonaEntity> {
    Optional<PersonaEntity> findByDocumento(String documento);
}
