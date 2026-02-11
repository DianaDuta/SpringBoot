package com.tema5.practica4.repository;

import com.tema5.practica4.entity.Empleado;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IEmpleadoRepository extends JpaRepository<Empleado, Integer> {
    // --- --- --- CONSULTAS --- --- ---
    //--------------- con nativeQuery -------------
    @Query(value = "SELECT * FROM Empleado e WHERE e.dSueldo > ?1", nativeQuery = true)
    List<Empleado> findBySueldoMayorQue(double dSueldo);

    //--------------- con parámetros con nombre ------------
    @Query("SELECT e FROM Empleado e WHERE e.nombre = :nombre AND e.apellidos = :apellidos")
    List<Empleado> findByNombreApellidos(@Param("nombre") String nombre, @Param("apellidos") String apellidos);

    // --- --- --- UPDATE --- --- ---
    @Modifying
    @Transactional
    @Query("UPDATE Empleado e SET e.nombre = :nombre, e.apellidos = :apellidos, e.dni = :dni, e.dSueldo = :dSueldo WHERE e.idEmpleado = :idEmpleado")
    int actualizarEmpleado(@Param("idEmpleado") int id,
                          @Param("nombre") String nombre,
                          @Param("apellidos") String apellidos,
                          @Param("dni") String dni,
                          @Param("dSueldo") double dSueldo
    );

    // --- --- --- DELETE --- --- ---
    @Modifying
    @Query("DELETE FROM Empleado e WHERE e.dni = :dni")
    void deleteDni(@Param("dni") String dni);

}
