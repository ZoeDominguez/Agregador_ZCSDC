package ar.edu.utn.dds.k3003.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ar.edu.utn.dds.k3003.facades.FachadaFuente;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "Fuente")
@NoArgsConstructor
public class Fuente {
    @Id
    private String id;
    private String nombre, endpoint;
    private FachadaFuente fachadaFuente;
    private List<Hecho> lista_hechos = new ArrayList<>();
    private Map<String, List<Hecho>> hechosXColeccion = new HashMap<>();

    public List<Hecho> obtenerHechos(String coleccionId) {
        return lista_hechos;
    }

    public Fuente(String id, String nombre, String endpoint) {
        this.id = id;
        this.nombre = nombre;
        this.endpoint = endpoint;
    }
}