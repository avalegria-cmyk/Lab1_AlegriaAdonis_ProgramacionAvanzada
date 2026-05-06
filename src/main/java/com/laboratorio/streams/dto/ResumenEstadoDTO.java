package com.laboratorio.streams.dto;

import com.laboratorio.streams.entity.EstadoTarea;

public class ResumenEstadoDTO {

    private EstadoTarea estado;
    private Long total;

    public ResumenEstadoDTO(EstadoTarea estado, Long total) {
        this.estado = estado;
        this.total = total;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public Long getTotal() {
        return total;
    }
}
