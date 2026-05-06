package com.laboratorio.streams.dto;

import com.laboratorio.streams.entity.EstadoTarea;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TareaRequestDTO {

    @NotBlank(message = "El titulo es obligatorio")
    @Size(min = 3, max = 150, message = "El titulo debe tener entre 3 y 150 caracteres")
    private String titulo;

    @NotBlank(message = "La descripcion es obligatoria")
    @Size(min = 5, max = 500, message = "La descripcion debe tener entre 5 y 500 caracteres")
    private String descripcion;

    @NotNull(message = "El estado es obligatorio")
    private EstadoTarea estado;

    @NotNull(message = "La prioridad es obligatoria")
    @Min(value = 1, message = "La prioridad minima es 1")
    @Max(value = 5, message = "La prioridad maxima es 5")
    private Integer prioridad;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }

    public Integer getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Integer prioridad) {
        this.prioridad = prioridad;
    }
}
