package com.api.hotel.repository;

import com.api.hotel.model.Reservas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservasRepository extends JpaRepository<Reservas, Long> {

}
