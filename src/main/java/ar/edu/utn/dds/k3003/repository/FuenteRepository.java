package ar.edu.utn.dds.k3003.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.model.Fuente;

@Repository
public interface FuenteRepository {

    Optional<Fuente> findById(String id);

    Fuente save(Fuente fuente);

    List<Fuente> findAll();

    void delete(Fuente Fuente);
}
