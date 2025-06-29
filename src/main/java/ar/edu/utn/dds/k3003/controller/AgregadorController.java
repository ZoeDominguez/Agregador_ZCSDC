package ar.edu.utn.dds.k3003.controller;

import ar.edu.utn.dds.k3003.facades.FachadaAgregador;
import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/agregador")
public class AgregadorController {

    private final FachadaAgregador fachadaAgregador;

    public AgregadorController(FachadaAgregador fachadaAgregador) {
        this.fachadaAgregador = fachadaAgregador;
    }

    @PatchMapping("/consenso")
    public ResponseEntity<Void> configurarConsenso(
            @RequestParam String coleccion,
            @RequestParam ConsensosEnum tipo) {
        fachadaAgregador.setConsensoStrategy(tipo, coleccion);
        return ResponseEntity.noContent().build();
    }

}