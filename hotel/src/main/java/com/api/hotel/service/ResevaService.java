package com.api.hotel.service;

import com.api.hotel.model.Huesped;
import com.api.hotel.model.Reservas;
import com.api.hotel.repository.HuespedRepository;
import com.api.hotel.repository.ReservasRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ResevaService {

    @Autowired
    private ReservasRepository ReservasRepository;

    //METODO MOSTRAE Reservas
    public List<Reservas> getAllReserva(){
        return  ReservasRepository.findAll();
    }

    //METODO CREAR CLIENTE
    public Reservas crearreservas(Reservas reservas){
        return ReservasRepository.save(reservas);
    }

    //METODO EDITAR CLIENTE
    public Reservas updatereservas(Reservas reservas) {
        return ReservasRepository.save(reservas);
    }

    //METODO ELIMINAR CLIENTE
    public void deletereservasById(Long id) {
        ReservasRepository.deleteById(id);
    }
}
