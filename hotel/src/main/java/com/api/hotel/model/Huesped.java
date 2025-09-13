package com.api.hotel.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Huesped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHuesped;

    private String nombre;
    private String identificacion;
    private String apellido;
    private String fechaNacimiento;
    private String nacionalidad;
    private String telefono;
    private String correo;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Reservas> reservas = new ArrayList<>();

    //public void setIdHuesped(Long id) {}
}
