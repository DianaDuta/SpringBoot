package com.tema5.practica4.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Trabajo")
public class Trabajo {
    //CAMPOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTrabajo")
    private int idTrabajo;

    @Column(name = "Nombre", nullable = false, length = 30)
    private String nombre;

    @Column (name = "Descripcion", length = 200)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)    //equivale a NOT NULL
    @JoinColumn(
            name = "IDCliente",
            nullable = false
    )
    private Cliente cliente;

    @ManyToMany
    @JoinTable(name = "TrabajoEmpleados",
            joinColumns = @JoinColumn(name = "IDTrabajo"),
            inverseJoinColumns = @JoinColumn(name = "IDEmpleado"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"IDTrabajo", "IDEmpleado"}))
    private Set<Empleado> empleados = new HashSet<>();

    //CONSTRUCTOR
    public Trabajo() {}

    //MÉTODOS
    public int getIdTrabajo() {
        return this.idTrabajo;
    }
    public void setIdTrabajo(int idTrabajo) {
        this.idTrabajo = idTrabajo;
    }

    public String getNombre() {
        return this.nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void addEmpleado(Empleado empleado) {
        empleado.getTrabajos().add(this);
        this.empleados.add(empleado);
    }

    public void removeEmpleado(Empleado empleado) {
        empleado.getTrabajos().remove(this);
        this.empleados.remove(empleado);
    }

}