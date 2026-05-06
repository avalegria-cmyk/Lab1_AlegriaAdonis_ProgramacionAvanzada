package com.laboratorio.streams.service.impl;

import com.laboratorio.streams.dto.ResumenEstadoDTO;
import com.laboratorio.streams.dto.TareaRequestDTO;
import com.laboratorio.streams.dto.TareaResponseDTO;
import com.laboratorio.streams.entity.EstadoTarea;
import com.laboratorio.streams.entity.Tarea;
import com.laboratorio.streams.exception.RecursoNoEncontradoException;
import com.laboratorio.streams.repository.TareaRepository;
import com.laboratorio.streams.service.TareaService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaServiceImpl implements TareaService {

    private final TareaRepository tareaRepository;

    public TareaServiceImpl(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    @Override
    public List<TareaResponseDTO> obtenerTareas(EstadoTarea estado) {
        List<Tarea> tareas = estado == null
                ? tareaRepository.findAll()
                : tareaRepository.findByEstado(estado);

        return tareas.stream().map(this::convertirAResponseDTO).toList();
    }

    @Override
    public Page<TareaResponseDTO> obtenerTareasPaginadas(EstadoTarea estado, Integer page, Integer size) {
        if (page == null || size == null) {
            throw new IllegalArgumentException("Para paginacion debes enviar page y size");
        }
        if (page < 0 || size <= 0) {
            throw new IllegalArgumentException("Los valores de page y size son invalidos");
        }

        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Tarea> pagina = estado == null
                ? tareaRepository.findAll(pageRequest)
                : tareaRepository.findByEstado(estado, pageRequest);

        return pagina.map(this::convertirAResponseDTO);
    }

    @Override
    public TareaResponseDTO obtenerTareaPorId(Long id) {
        Tarea tarea = buscarTareaPorId(id);
        return convertirAResponseDTO(tarea);
    }

    @Override
    public TareaResponseDTO crearTarea(TareaRequestDTO requestDTO) {
        Tarea tarea = new Tarea();
        aplicarDatos(tarea, requestDTO);
        Tarea guardada = tareaRepository.save(tarea);
        return convertirAResponseDTO(guardada);
    }

    @Override
    public TareaResponseDTO actualizarTarea(Long id, TareaRequestDTO requestDTO) {
        Tarea existente = buscarTareaPorId(id);
        aplicarDatos(existente, requestDTO);
        Tarea actualizada = tareaRepository.save(existente);
        return convertirAResponseDTO(actualizada);
    }

    @Override
    public void eliminarTarea(Long id) {
        Tarea existente = buscarTareaPorId(id);
        tareaRepository.delete(existente);
    }

    @Override
    public List<ResumenEstadoDTO> obtenerResumenPorEstado() {
        List<Object[]> resultados = tareaRepository.contarTareasPorEstado();
        return resultados.stream()
                .map(row -> new ResumenEstadoDTO((EstadoTarea) row[0], (Long) row[1]))
                .toList();
    }

    private Tarea buscarTareaPorId(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la tarea con id: " + id));
    }

    private void aplicarDatos(Tarea tarea, TareaRequestDTO requestDTO) {
        tarea.setTitulo(requestDTO.getTitulo());
        tarea.setDescripcion(requestDTO.getDescripcion());
        tarea.setEstado(requestDTO.getEstado());
        tarea.setPrioridad(requestDTO.getPrioridad());
    }

    private TareaResponseDTO convertirAResponseDTO(Tarea tarea) {
        TareaResponseDTO dto = new TareaResponseDTO();
        dto.setId(tarea.getId());
        dto.setTitulo(tarea.getTitulo());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setEstado(tarea.getEstado());
        dto.setPrioridad(tarea.getPrioridad());
        dto.setFechaCreacion(tarea.getFechaCreacion());
        return dto;
    }
}
