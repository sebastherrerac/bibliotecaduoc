package com.example.Salas.Bibliotecas.Model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

public class Estudiante {

    private Integer id;
    private String run;
    private String nombres;
    private String correo;
    private char jornada;
    private Integer telefono;
    private String codigo_carrera;


}
