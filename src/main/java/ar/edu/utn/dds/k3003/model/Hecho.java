package ar.edu.utn.dds.k3003.model;

import java.time.LocalDate;
import java.util.Objects;

import lombok.Data;

@Data
public class Hecho {
    private String titulo, descripcion, lugar, id;
    private String coleccionNombre;
    private LocalDate fecha, fecha_carga;
    private String origen;

    public Hecho(String titulo, String id, String coleccion) {
        this.titulo = titulo;
        this.id = id;
        this.coleccionNombre = coleccion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Hecho hecho = (Hecho) o;
        return Objects.equals(titulo, hecho.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo);
    }

}