package com.tema5.practica4.repository;

import com.tema5.practica4.entity.Trabajo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface ITrabajoRepository extends JpaRepository<Trabajo, Integer> {

    // --- --- --- CONSULTAS --- --- ---



    // --- --- --- UPDATE --- --- ---
    @Modifying
    @Transactional
    @Query("UPDATE Trabajo t SET t.nombre = :nombre, t.descripcion = :descripcion WHERE t.idTrabajo = :idTrabajo")
    int actualizarTrabajo(@Param("idTrabajo") int id,
                          @Param("nombre") String nombre,
                          @Param("descripcion") String descripcion
    );

    // --- --- --- DELETE --- --- ---
    @Modifying
    @Transactional
    @Query("DELETE FROM Trabajo t WHERE t.idTrabajo = :idTrabajo")
    void borrarTrabajo(@Param("idTrabajo") int idTrabajo);

}
