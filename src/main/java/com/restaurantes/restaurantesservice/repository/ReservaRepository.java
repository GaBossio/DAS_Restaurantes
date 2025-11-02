package com.restaurantes.restaurantesservice.repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ReservaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @SuppressWarnings("unchecked")
    public List<Object[]> callSpGetFutureReservas(Integer nroRestaurante, java.sql.Date fechaDesde, java.sql.Date fechaHasta) {
        Query query = entityManager.createNativeQuery(
                "EXEC sp_get_future_reservas :nro_restaurante, :fecha_desde, :fecha_hasta");
        query.setParameter("nro_restaurante", nroRestaurante);
        query.setParameter("fecha_desde", fechaDesde);
        query.setParameter("fecha_hasta", fechaHasta);
        return query.getResultList();
    }
}