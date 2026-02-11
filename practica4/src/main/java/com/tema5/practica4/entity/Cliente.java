package com.tema5.practica4.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Cliente")
public class Cliente {
    //CAMPOS
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCliente", nullable = false)
    private int idCliente;

    @Column(name = "Nombre", nullable = false, length = 30)
    private String nombre;

    @Column(name = "Apellidos", nullable = false, length = 70)
    private String apellidos;

    @Column(name = "FechaNac", nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaNac;

    @Column(name = "Sexo", nullable = false)
    private char cSexo;

    @Column(name = "Casado", nullable = false)
    private boolean bCasado;

    @OneToMany(
            mappedBy = "cliente",
            fetch = FetchType.LAZY,
            cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE}
    )
    private Set<Trabajo> trabajos = new HashSet<>();

    //CONSTRUCTOR
    public Cliente() {
    }

    //MÉTODOS

    public int getIdCliente() {
        return this.idCliente;
    }
    public void setIdCliente(int iId_Cliente) {
        this.idCliente = iId_Cliente;
    }

    public String getNombre() {
        return this.nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return this.apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNac() {
        return this.fechaNac;
    }
    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public char getSexo() {
        return this.cSexo;
    }
    public void setSexo(char cSexo) {
        this.cSexo = cSexo;
    }

    public boolean isCasado() {
        return bCasado;
    }
    public void setCasado(boolean bCasado) {
        this.bCasado = bCasado;
    }

}