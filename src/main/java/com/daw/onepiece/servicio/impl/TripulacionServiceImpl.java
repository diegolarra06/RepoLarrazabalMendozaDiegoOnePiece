package com.daw.onepiece.servicio.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.daw.onepiece.dtos.MiembroTripulacionDTO;
import com.daw.onepiece.dtos.TripulacionDTO;
import com.daw.onepiece.entities.PirataEntity;
import com.daw.onepiece.entities.ReclutamientoEntity;
import com.daw.onepiece.entities.TripulacionEntity;
import com.daw.onepiece.repositorios.PirataRepository;
import com.daw.onepiece.repositorios.ReclutamientoRepository;
import com.daw.onepiece.repositorios.TripulacionRepository;
import com.daw.onepiece.servicio.interfaces.TripulacionService;

@Service
public class TripulacionServiceImpl implements TripulacionService {

    private final TripulacionRepository tripulacionRepository;
    private final ReclutamientoRepository reclutamientoRepository;
    private final PirataRepository pirataRepository;

    public TripulacionServiceImpl(TripulacionRepository tripulacionRepository,
                                  ReclutamientoRepository reclutamientoRepository,
                                  PirataRepository pirataRepository) {
        this.tripulacionRepository = tripulacionRepository;
        this.reclutamientoRepository = reclutamientoRepository;
        this.pirataRepository = pirataRepository;
    }

    @Override
    public List<TripulacionDTO> buscarTripulaciones(String nombre, String barco, Boolean soloActivas) {
        String n = (nombre != null && !nombre.trim().isEmpty()) ? nombre.trim() : null;
        String b = (barco != null && !barco.trim().isEmpty()) ? barco.trim() : null;
        return tripulacionRepository.buscarTripulaciones(n, b, soloActivas);
    }

    @Override
    public TripulacionEntity obtenerTripulacion(Long id) {
        return tripulacionRepository.findById(id).orElse(null);
    }

    @Override
    public List<MiembroTripulacionDTO> listarMiembros(Long idTripulacion) {
        return reclutamientoRepository.listarMiembrosActuales(idTripulacion);
    }

    @Override
    public Integer agregarMiembro(Long idTripulacion, Integer idPirata, String rol) {
        TripulacionEntity t = tripulacionRepository.findById(idTripulacion).orElse(null);
        PirataEntity p = pirataRepository.findById(idPirata).orElse(null);
        if (t == null || p == null) return 0;

        // Si ya estaba en otra banda => desactivar reclutamiento actual
        reclutamientoRepository.desactivarReclutamientosDelPirata(idPirata);

        ReclutamientoEntity r = new ReclutamientoEntity();
        r.setTripulacion(t);
        r.setPirata(p);
        r.setRol(rol);
        r.setEsMiembroActual(true);

        return reclutamientoRepository.save(r).getId();
    }

    @Override
    public Integer eliminarMiembro(Long idTripulacion, Integer idPirata) {
        return reclutamientoRepository.eliminarMiembroActual(idPirata, idTripulacion);
    }

    @Override
    public Long insertarTripulacion(String nombre, String barco, Boolean estaActiva) {
        TripulacionEntity t = new TripulacionEntity();
        t.setNombre(nombre);
        t.setBarco(barco);
        t.setEstaActiva(estaActiva != null ? estaActiva : Boolean.FALSE);
        return tripulacionRepository.save(t).getId();
    }

    @Override
    public Long actualizarTripulacion(Long id, String nombre, String barco, Boolean estaActiva) {
        TripulacionEntity t = tripulacionRepository.findById(id).orElse(null);
        if (t == null) return 0L;

        t.setNombre(nombre);
        t.setBarco(barco);
        t.setEstaActiva(estaActiva != null ? estaActiva : Boolean.FALSE);

        return tripulacionRepository.save(t).getId();
    }

    @Override
    public Long borrarTripulacionLogico(Long id) {
        TripulacionEntity t = tripulacionRepository.findById(id).orElse(null);
        if (t == null) return 0L;
        t.setEstaActiva(false);
        return tripulacionRepository.save(t).getId();
    }

    @Override
    public List<TripulacionEntity> listarTripulacionesActivas() {
        return tripulacionRepository.listarTripulacionesActivas();
    }
}
