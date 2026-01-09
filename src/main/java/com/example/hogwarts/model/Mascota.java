package com.example.hogwarts.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;

@Data
@Entity
@Table(name = "mascota")
public class Mascota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mascota")
    private Long idMascota;

    @Column(name = "id_estudiante")
    private Long idEstudiante;

    //@Column(name = "nombre")
    private String nombre;

    //@Column(name = "especie")
    private String especie;
}