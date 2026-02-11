package com.tema5.practica4.repository;


import com.tema5.practica4.entity.Cliente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.List;

public interface IClienteRepository extends JpaRepository<Cliente, Integer> {

    // --- --- --- CONSULTAS --- --- ---
    //--------------- con nativeQuery ----------------------
    @Query(value = "SELECT * FROM Cliente c WHERE c.sexo = ?1", nativeQuery = true)
    List<Cliente> findUserBySexo(char sexo);

    @Query(value = "SELECT * FROM Cliente", nativeQuery = true)
    List<Cliente> findAll();

    //--------------- con parámetros con nombre ------------
    @Query("SELECT c FROM Cliente c WHERE c.apellidos = :apellidos AND c.nombre = :nombre")
    List<Cliente> findByApellidosNombre(@Param("apellidos") String apellidos, @Param("nombre") String nombre);

    // --- --- --- UPDATE --- --- ---
    @Modifying
    @Transactional
    @Query("UPDATE Cliente c SET c.nombre = :nombre, c.apellidos = :apellidos, c.fechaNac = :fechaNac, c.cSexo = :cSexo, c.bCasado = :bCasado WHERE c.idCliente = :idCliente")
    int actualizarCliente(@Param("idCliente") int id,
                          @Param("nombre") String nombre,
                          @Param("apellidos") String apellidos,
                          @Param("fechaNac") LocalDate fechaNac,
                          @Param("cSexo") char cSexo,
                          @Param("bCasado") boolean bCasado
    );

    // --- --- --- DELETE --- --- ---
    @Modifying
    @Transactional
    @Query("DELETE FROM Cliente c WHERE c.idCliente = :idCliente")
    void borrarCliente(@Param("idCliente") int iID_Cliente);
}
