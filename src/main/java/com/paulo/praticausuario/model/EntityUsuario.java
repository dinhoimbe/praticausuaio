package com.paulo.praticausuario.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EntityUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nombre;
    private int edad;

    public EntityUsuario() {
    }

    public EntityUsuario(int edad, String nombre) {
        this.edad = edad;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public int getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "EntityUsuario{" +
                "edad=" + edad +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
