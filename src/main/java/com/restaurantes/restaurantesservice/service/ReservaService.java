package com.restaurantes.restaurantesservice.service;
import com.restaurantes.restaurantesservice.dto.ReservaDTO;
import com.restaurantes.restaurantesservice.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public List<ReservaDTO> getFutureReservas(Integer nroRestaurante, Date fechaDesde, Date fechaHasta) {
        List<Object[]> results = reservaRepository.callSpGetFutureReservas(nroRestaurante, fechaDesde, fechaHasta);

        return results.stream().map(r -> {
            ReservaDTO dto = new ReservaDTO();
            dto.setCodReserva((Integer) r[0]);
            dto.setFechaReserva((Date) r[1]);
            dto.setHoraReserva((java.sql.Time) r[2]);
            dto.setClienteApellido((String) r[3]);
            dto.setClienteNombre((String) r[4]);
            dto.setNomSucursal((String) r[5]);
            dto.setCalle((String) r[6]);
            dto.setNroCalle((Integer) r[7]);
            dto.setMinTolerenciaReserva((Integer) r[8]);
            dto.setCantAdultos((Integer) r[9]);
            dto.setCantMenores((Integer) r[10]);
            dto.setCostoReserva((java.math.BigDecimal) r[11]);
            return dto;
        }).collect(Collectors.toList());
    }
}
