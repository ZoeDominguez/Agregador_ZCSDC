package ar.edu.utn.dds.k3003.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.model.Fuente;

@Repository
@Primary
public interface FuenteRepositoryImpl extends CrudRepository<Fuente, String>, FuenteRepository {

}
