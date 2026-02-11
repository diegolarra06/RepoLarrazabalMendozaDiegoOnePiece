package com.daw.onepiece.servicio.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.daw.onepiece.dtos.RecompensaDTO;
import com.daw.onepiece.entities.PirataEntity;
import com.daw.onepiece.entities.RecompensaEntity;
import com.daw.onepiece.entities.TesoreriaEntity;
import com.daw.onepiece.repositorios.PirataRepository;
import com.daw.onepiece.repositorios.RecompensaRepository;
import com.daw.onepiece.repositorios.TesoreriaRepository;
import com.daw.onepiece.servicio.interfaces.RecompensaService;

@Service
public class RecompensaServiceImpl implements RecompensaService {

    private final RecompensaRepository recompensaRepository;
    private final PirataRepository pirataRepository;
    private final TesoreriaRepository tesoreriaMarinaRepository;

    public RecompensaServiceImpl(RecompensaRepository recompensaRepository,
                                 PirataRepository pirataRepository,
                                 TesoreriaRepository tesoreriaMarinaRepository) {
        this.recompensaRepository = recompensaRepository;
        this.pirataRepository = pirataRepository;
        this.tesoreriaMarinaRepository = tesoreriaMarinaRepository;
    }

    @Override
    public List<RecompensaDTO> buscarRecompensas(Integer id, String nombrePirata, Long idTripulacion,
                                                BigDecimal cantidadMin, Boolean soloVigentes) {
        String n = (nombrePirata != null && !nombrePirata.trim().isEmpty()) ? nombrePirata.trim() : null;
        return recompensaRepository.buscarRecompensas(id, n, idTripulacion, cantidadMin, soloVigentes);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer emitirRecompensa(Integer idPirata, BigDecimal cantidad) {
        if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }

        PirataEntity pirata = pirataRepository.findById(idPirata).orElse(null);
        if (pirata == null || !Boolean.TRUE.equals(pirata.getEstaActivo())) {
            throw new IllegalArgumentException("Pirata no válido o inactivo");
        }

      
        recompensaRepository.desactivarRecompensaVigenteDelPirata(idPirata);

    
        RecompensaEntity r = new RecompensaEntity();
        r.setPirata(pirata);
        r.setCantidad(cantidad);
        r.setEstaVigente(true);
        RecompensaEntity guardada = recompensaRepository.save(r);

        
        TesoreriaEntity op = new TesoreriaEntity();
        op.setImporte(new BigDecimal("-10000"));
        op.setFechaOperacion(LocalDateTime.now());
        op.setTipoOperacion("EMISION RECOMPENSA");
        tesoreriaMarinaRepository.save(op);

        return guardada.getId();
    }

    @Override
    public Integer actualizarRecompensa(Integer id, Integer idPirata, BigDecimal cantidad, Boolean estaVigente) {
        RecompensaEntity r = recompensaRepository.findById(id).orElse(null);
        PirataEntity p = pirataRepository.findById(idPirata).orElse(null);
        if (r == null || p == null) return 0;

        r.setPirata(p);
        r.setCantidad(cantidad);
        r.setEstaVigente(estaVigente != null ? estaVigente : Boolean.FALSE);

        return recompensaRepository.save(r).getId();
    }

    @Override
    public Integer borrarRecompensaLogico(Integer id) {
        RecompensaEntity r = recompensaRepository.findById(id).orElse(null);
        if (r == null) return 0;
        r.setEstaVigente(false);
        return recompensaRepository.save(r).getId();
    }

    @Override
    public List<PirataEntity> listarPiratasActivos() {
        return pirataRepository.listarPiratasActivos();
    }
}
