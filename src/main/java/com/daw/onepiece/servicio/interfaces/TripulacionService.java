package com.daw.onepiece.servicio.interfaces;

import java.util.List;

import com.daw.onepiece.dtos.MiembroTripulacionDTO;
import com.daw.onepiece.dtos.TripulacionDTO;
import com.daw.onepiece.entities.TripulacionEntity;

public interface TripulacionService {

    List<TripulacionDTO> buscarTripulaciones(String nombre, String barco, Boolean soloActivas);

    TripulacionEntity obtenerTripulacion(Long id);

    List<MiembroTripulacionDTO> listarMiembros(Long idTripulacion);

    Integer agregarMiembro(Long idTripulacion, Integer idPirata, String rol);

    Integer eliminarMiembro(Long idTripulacion, Integer idPirata);

    Long insertarTripulacion(String nombre, String barco, Boolean estaActiva);

    Long actualizarTripulacion(Long id, String nombre, String barco, Boolean estaActiva);

    Long borrarTripulacionLogico(Long id);

    List<TripulacionEntity> listarTripulacionesActivas();
}
