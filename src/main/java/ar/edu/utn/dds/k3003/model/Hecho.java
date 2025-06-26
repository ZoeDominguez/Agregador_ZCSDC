package ar.edu.utn.dds.k3003.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Hecho")
public class Hecho {

    @Id
    @Column(name = "id", nullable = false, unique = true)
    private String id;

    @Column(name = "nombre_coleccion", nullable = false)
    private String coleccionNombre;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    @Column(name = "lugar", nullable = false)
    private String lugar;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "fecha_carga", nullable = false)
    private LocalDate fecha_carga;

    @Column(name = "origen", nullable = false)
    private String origen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Fuente_id", referencedColumnName = "id")
    private Fuente fuente;

    public Hecho() {
    }

    public Hecho(String id, String nombreColeccion, String titulo) {
        this.id = id;
        this.coleccionNombre = nombreColeccion;
        this.titulo = titulo;
        this.fechaCreacion = LocalDateTime.now();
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