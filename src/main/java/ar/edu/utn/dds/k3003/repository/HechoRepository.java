package ar.edu.utn.dds.k3003.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ar.edu.utn.dds.k3003.model.Hecho;

@Repository
public interface HechoRepository {

    Optional<Hecho> findById(String id);

    Hecho save(Hecho hecho);

    List<Hecho> findAll();

    @Query("SELECT h.coleccionId, h FROM Hecho h WHERE h.fuente.id = :fuenteId")
    List<Object[]> findHechosGroupedByColeccion(String fuenteId);

    default Map<String, List<Hecho>> getHechosAgrupadosPorColeccion(String fuenteId) {
        return findHechosGroupedByColeccion(fuenteId).stream()
                .collect(Collectors.groupingBy(
                        arr -> (String) arr[0],
                        Collectors.mapping(arr -> (Hecho) arr[1], Collectors.toList())));
    }
}
