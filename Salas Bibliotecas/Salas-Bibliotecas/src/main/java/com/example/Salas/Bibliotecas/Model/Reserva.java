package com.example.Salas.Bibliotecas.Model;

import java.sql.Date;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

public class Reserva {

    private Integer id;
    private Date fecha_solitada;
    private Date hora_solicitada;
    private Date hora_cierre;
    private Integer estado;
    


}
