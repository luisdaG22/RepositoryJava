package com.api.hotel.service;

import com.api.hotel.model.Huesped;
import com.api.hotel.repository.HuespedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class HuespedService {

    @Autowired
    private HuespedRepository huespedRepository;

    //METODO MOSTRAE CLIENTES
    public List<Huesped> getAllHuespedes(){
        return  huespedRepository.findAll();
    }

    //METODO CREAR CLIENTE
    public Huesped createHuesped(Huesped huesped){
        return huespedRepository.save(huesped);
    }

    //METODO EDITAR CLIENTE
    public Huesped updateHuesped(Huesped huesped) {
        return huespedRepository.save(huesped);
    }

    //METODO ELIMINAR CLIENTE

    public void deleteHuespedById(Long id) {
        huespedRepository.deleteById(id);
    }
}
