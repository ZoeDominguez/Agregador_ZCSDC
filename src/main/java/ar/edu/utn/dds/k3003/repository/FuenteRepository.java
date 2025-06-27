package ar.edu.utn.dds.k3003.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.model.Fuente;

@Repository
public interface FuenteRepository extends JpaRepository<Fuente, String> {

    Optional<Fuente> findById(String id);

    Fuente save(Fuente fuente);

    List<Fuente> findAll();
}
