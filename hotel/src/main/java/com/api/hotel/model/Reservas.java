package com.api.hotel.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class Reservas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReserva;

    private String fechaEntrada;
    private String fechaSalida;
    private double valor;
    private String fromaPago;
    private String ubicacion;
    private double cantidadPersonas;

}
