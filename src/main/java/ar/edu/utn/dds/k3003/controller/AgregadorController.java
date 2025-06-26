package ar.edu.utn.dds.k3003.controller;

import ar.edu.utn.dds.k3003.app.Fachada;
import ar.edu.utn.dds.k3003.facades.FachadaAgregador;
import ar.edu.utn.dds.k3003.facades.FachadaFuente;
import ar.edu.utn.dds.k3003.facades.dtos.ColeccionDTO;
import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;
import ar.edu.utn.dds.k3003.facades.dtos.FuenteDTO;
import ar.edu.utn.dds.k3003.facades.dtos.HechoDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class AgregadorController {

    private final FachadaAgregador fachadaAgregador;

    @Autowired
    public AgregadorController(FachadaAgregador fachadaAgregador) {
        this.fachadaAgregador = fachadaAgregador;
    }
    /*
     * @GetMapping
     * public ResponseEntity<List<ColeccionDTO>> listarColecciones() {
     * return ResponseEntity.ok(fachadaFuente.colecciones());
     * }
     * 
     * @GetMapping("/{nombre}")
     * public ResponseEntity<ColeccionDTO> obtenerColeccion(@PathVariable String
     * nombre) {
     * return ResponseEntity.ok(fachadaFuente.buscarColeccionXId(nombre));
     * }
     * 
     * @PostMapping
     * public ResponseEntity<ColeccionDTO> crearColeccion(@RequestBody ColeccionDTO
     * coleccion) {
     * return ResponseEntity.ok(fachadaFuente.agregar(coleccion));
     * }
     */

    @GetMapping("fuentes")
    public ResponseEntity<List<FuenteDTO>> fuentes() {
        return ResponseEntity.ok(fachadaAgregador.fuentes());
    }

    @PostMapping("fuentes")
    public ResponseEntity<FuenteDTO> agregarFuente(@RequestBody FuenteDTO fuenteDTO) {
        return ResponseEntity.ok(fachadaAgregador.agregar(fuenteDTO));
    }

    @GetMapping("coleccion/{nombre}/hechos")
    public ResponseEntity<List<HechoDTO>> hechos(@PathVariable String nombre) {
        return ResponseEntity.ok(fachadaAgregador.hechos(nombre));
    }

    @PatchMapping("consenso")
    public ResponseEntity<Void> configurarConsenso(
            @RequestParam String coleccion,
            @RequestParam ConsensosEnum tipo) {
        fachadaAgregador.setConsensoStrategy(tipo, coleccion);
        return ResponseEntity.noContent().build();
    }

}