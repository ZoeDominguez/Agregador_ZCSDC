package ar.edu.utn.dds.k3003.controller.dtos;

import ar.edu.utn.dds.k3003.facades.dtos.ConsensosEnum;

public class ConsensoRequest {
    private ConsensosEnum tipo;

    public ConsensosEnum getTipo() {
        return tipo;
    }

    public void setTipo(ConsensosEnum tipo) {
        this.tipo = tipo;
    }
}
