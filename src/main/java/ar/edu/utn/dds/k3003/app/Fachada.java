package ar.edu.utn.dds.k3003.app;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.edu.utn.dds.k3003.facades.FachadaAgregador;
import ar.edu.utn.dds.k3003.facades.FachadaFuente;
import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;
import ar.edu.utn.dds.k3003.facades.dtos.FuenteDTO;
import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;
import ar.edu.utn.dds.k3003.model.Agregador;
import ar.edu.utn.dds.k3003.model.Fuente;
import ar.edu.utn.dds.k3003.model.Hecho;
import ar.edu.utn.dds.k3003.repository.ColeccionRepository;
import ar.edu.utn.dds.k3003.repository.InMemoryColeccionRepo;

@Service
public class Fachada implements FachadaAgregador {

  private Agregador agregador = new Agregador();

  private ColeccionRepository coleccionRepository;

  protected Fachada() {
    this.coleccionRepository = new InMemoryColeccionRepo();
  }

  @Autowired
  public Fachada(ColeccionRepository coleccionRepository) {
    this.coleccionRepository = coleccionRepository;
  }

  @Override
  public FuenteDTO agregar(FuenteDTO fuenteDto) {
    String id = UUID.randomUUID().toString();
    Fuente fuente = new Fuente(id, fuenteDto.nombre(), fuenteDto.endpoint());
    return convertirAFuenteDTO(agregador.agregarFuente(fuente));
  }

  @Override
  public List<FuenteDTO> fuentes() {
    return agregador.getLista_fuentes().stream().map(this::convertirAFuenteDTO).collect(Collectors.toList());
  }

  @Override
  public FuenteDTO buscarFuenteXId(String fuenteId) throws NoSuchElementException {
    Fuente fuente = agregador.getLista_fuentes().stream().filter(f -> f.getId().equals(fuenteId)).findFirst()
        .orElse(null);
    if (fuente == null) {
      throw new NoSuchElementException("Fuente no encontrada: " + fuenteId);
    }
    ;
    return convertirAFuenteDTO(fuente);
  }

  @Override
  public List<HechoDTO> hechos(String nombreColeccion) throws NoSuchElementException {
    List<Hecho> hechosModelo = agregador.obtenerHechosPorColeccion(nombreColeccion);

    if (hechosModelo == null || hechosModelo.isEmpty()) {
      throw new NoSuchElementException("Busqueda no encontrada: " + nombreColeccion);
    }
    return hechosModelo.stream()
        .map(this::convertirADTO)
        .collect(Collectors.toList());
  }

  @Override
  public void addFachadaFuentes(String fuenteId, FachadaFuente fuente) {
    agregador.agregarFachadaAFuente(fuenteId, fuente);
  }

  @Override
  public void setConsensoStrategy(ConsensosEnum tipoConsenso, String nombreColeccion)
      throws InvalidParameterException {
    agregador.configurarConsenso(tipoConsenso, nombreColeccion);
  }

  private HechoDTO convertirADTO(Hecho hecho) {
    return new HechoDTO(hecho.getId(), hecho.getColeccionNombre(), hecho.getTitulo());
  }

  private FuenteDTO convertirAFuenteDTO(Fuente fuente) {
    return new FuenteDTO(fuente.getId(), fuente.getNombre(), fuente.getEndpoint());
  }

}