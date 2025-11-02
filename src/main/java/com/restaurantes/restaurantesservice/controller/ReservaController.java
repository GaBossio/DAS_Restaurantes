package com.restaurantes.restaurantesservice.controller;

import com.restaurantes.restaurantesservice.dto.ReservaDTO;
import com.restaurantes.restaurantesservice.service.ReservaService;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping("/futuras")
    public List<ReservaDTO> getFutureReservas(
            @RequestParam(required = false) Integer nroRestaurante,
            @RequestParam(required = false) Date fechaDesde,
            @RequestParam(required = false) Date fechaHasta) {
        return reservaService.getFutureReservas(nroRestaurante, fechaDesde, fechaHasta);
    }
}