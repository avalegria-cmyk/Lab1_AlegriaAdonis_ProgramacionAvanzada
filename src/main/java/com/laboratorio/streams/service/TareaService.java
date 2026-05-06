package com.laboratorio.streams.service;

import com.laboratorio.streams.dto.ResumenEstadoDTO;
import com.laboratorio.streams.dto.TareaRequestDTO;
import com.laboratorio.streams.dto.TareaResponseDTO;
import com.laboratorio.streams.entity.EstadoTarea;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TareaService {

    List<TareaResponseDTO> obtenerTareas(EstadoTarea estado);

    Page<TareaResponseDTO> obtenerTareasPaginadas(EstadoTarea estado, Integer page, Integer size);

    TareaResponseDTO obtenerTareaPorId(Long id);

    TareaResponseDTO crearTarea(TareaRequestDTO requestDTO);

    TareaResponseDTO actualizarTarea(Long id, TareaRequestDTO requestDTO);

    void eliminarTarea(Long id);

    List<ResumenEstadoDTO> obtenerResumenPorEstado();
}
