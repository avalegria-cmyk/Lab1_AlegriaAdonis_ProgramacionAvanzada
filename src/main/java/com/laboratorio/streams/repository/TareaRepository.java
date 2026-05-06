package com.laboratorio.streams.repository;

import com.laboratorio.streams.entity.EstadoTarea;
import com.laboratorio.streams.entity.Tarea;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByEstado(EstadoTarea estado);

    Page<Tarea> findByEstado(EstadoTarea estado, Pageable pageable);

    @Query("SELECT t.estado, COUNT(t) FROM Tarea t GROUP BY t.estado")
    List<Object[]> contarTareasPorEstado();
}
