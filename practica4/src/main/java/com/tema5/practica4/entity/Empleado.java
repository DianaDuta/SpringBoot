package com.tema5.practica4.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Empleado")
public class Empleado {
    //-------------------
    //CAMPOS
    //-------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEmpleado")
    private int idEmpleado;

    @Column(name = "Nombre", nullable = false, length = 30)
    private String nombre;

    @Column(name = "Apellidos", nullable = false, length = 70)
    private String apellidos;

    @Column(name = "DNI", nullable = false, length = 9, unique = true)
    private String dni;

    @Column(name = "Sueldo", nullable = false)
    private double dSueldo;

    @ManyToMany(
            mappedBy = "empleados",
            fetch = FetchType.LAZY,
            cascade = {CascadeType.PERSIST, CascadeType.MERGE}
    )
    private Set<Trabajo> trabajos = new HashSet<>();

    //-------------------
    //CONSTRUCTORES
    //-------------------

    public Empleado(String nombre, String apellidos, String dni, double dSueldo) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.dSueldo = dSueldo;
    }

    public Empleado() {}

    //-------------------
    //MÉTODOS
    //-------------------
    // -- ID --
    public int getIdEmpleado() {
        return idEmpleado;
    }
    public void setIdEmpleado(int id) {
        this.idEmpleado = id;
    }

    // -- Nombre --
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // -- Apellidos --
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    // -- DNI --
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }

    // -- Sueldo --
    public double getSueldo() {
        return dSueldo;
    }
    public void setSueldo(double dSueldo) {
        this.dSueldo = dSueldo;
    }

    // -- Trabajos --
    public Set<Trabajo> getTrabajos() {
        return trabajos;
    }
    public void setTrabajos(Set<Trabajo> trabajos) {
        this.trabajos = trabajos;
    }

    public void addTrabajo(Trabajo trabajo) {
        trabajos.add(trabajo);
        trabajo.addEmpleado(this);
    }

    public void removeTrabajo(Trabajo trabajo) {
        trabajos.remove(trabajo);
        trabajo.removeEmpleado(this);
    }

}

