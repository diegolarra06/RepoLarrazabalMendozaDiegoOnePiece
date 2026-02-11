package com.daw.onepiece.servicio.interfaces;

import java.math.BigDecimal;
import java.util.List;

import com.daw.onepiece.dtos.RecompensaDTO;
import com.daw.onepiece.entities.PirataEntity;

public interface RecompensaService {

    List<RecompensaDTO> buscarRecompensas(Integer id, String nombrePirata, Long idTripulacion, BigDecimal cantidadMin, Boolean soloVigentes);

    Integer emitirRecompensa(Integer idPirata, BigDecimal cantidad);

    Integer actualizarRecompensa(Integer id, Integer idPirata, BigDecimal cantidad, Boolean estaVigente);

    Integer borrarRecompensaLogico(Integer id);

    List<PirataEntity> listarPiratasActivos();
}
