package ar.edu.utn.dds.k3003.repository;

import ar.edu.utn.dds.k3003.model.Coleccion;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public interface ColeccionRepository {

  Optional<Coleccion> findById(String id);

  Coleccion save(Coleccion col);

  List<Coleccion> findAll();

}
