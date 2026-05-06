package com.laboratorio.streams.controller;

import com.laboratorio.streams.dto.ResumenEstadoDTO;
import com.laboratorio.streams.dto.TareaRequestDTO;
import com.laboratorio.streams.dto.TareaResponseDTO;
import com.laboratorio.streams.entity.EstadoTarea;
import com.laboratorio.streams.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public ResponseEntity<?> listarTareas(
            @RequestParam(required = false) EstadoTarea estado,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        if (page != null || size != null) {
            Page<TareaResponseDTO> tareasPaginadas = tareaService.obtenerTareasPaginadas(estado, page, size);
            return ResponseEntity.ok(tareasPaginadas);
        }

        List<TareaResponseDTO> tareas = tareaService.obtenerTareas(estado);
        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> obtenerTareaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tareaService.obtenerTareaPorId(id));
    }

    @PostMapping
    public ResponseEntity<TareaResponseDTO> crearTarea(@Valid @RequestBody TareaRequestDTO requestDTO) {
        TareaResponseDTO creada = tareaService.crearTarea(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> actualizarTarea(
            @PathVariable Long id,
            @Valid @RequestBody TareaRequestDTO requestDTO) {
        return ResponseEntity.ok(tareaService.actualizarTarea(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        tareaService.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/resumen")
    public ResponseEntity<List<ResumenEstadoDTO>> resumenPorEstado() {
        return ResponseEntity.ok(tareaService.obtenerResumenPorEstado());
    }
}
