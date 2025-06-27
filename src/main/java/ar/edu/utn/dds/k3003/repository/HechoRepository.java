package ar.edu.utn.dds.k3003.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.model.Hecho;

@Repository
public interface HechoRepository extends JpaRepository<Hecho, String> {

    Optional<Hecho> findById(String id);

    Hecho save(Hecho hecho);

    List<Hecho> findAll();

}
