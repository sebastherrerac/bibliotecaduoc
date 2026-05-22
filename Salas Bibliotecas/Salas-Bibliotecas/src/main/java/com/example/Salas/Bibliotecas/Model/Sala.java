package com.example.Salas.Bibliotecas.Model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

public class Sala {

    private Integer codigo;
    private String nombre;
    private Integer capacidad;
    private Integer id_instituto;
    private Integer id_tipo;




}
