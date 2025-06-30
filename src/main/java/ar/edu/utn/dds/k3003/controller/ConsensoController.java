package ar.edu.utn.dds.k3003.controller;

import ar.edu.utn.dds.k3003.controller.dtos.ConsensoRequest;
import ar.edu.utn.dds.k3003.facades.FachadaAgregador;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consenso")
public class ConsensoController {

    private final FachadaAgregador fachadaAgregador;

    public ConsensoController(FachadaAgregador fachadaAgregador) {
        this.fachadaAgregador = fachadaAgregador;
    }

    @PatchMapping
    public ResponseEntity<Void> configurarConsenso(
            @RequestParam String coleccion,
            @RequestBody ConsensoRequest request) {

        fachadaAgregador.setConsensoStrategy(request.getTipo(), coleccion);
        return ResponseEntity.noContent().build();
    }

}