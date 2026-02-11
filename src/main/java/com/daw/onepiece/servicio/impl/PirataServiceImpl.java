package com.daw.onepiece.servicio.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.daw.onepiece.dtos.PirataDTO;
import com.daw.onepiece.entities.IslaEntity;
import com.daw.onepiece.entities.PirataEntity;
import com.daw.onepiece.repositorios.IslaRepository;
import com.daw.onepiece.repositorios.PirataRepository;
import com.daw.onepiece.servicio.interfaces.PirataService;

@Service
public class PirataServiceImpl implements PirataService {

    private final PirataRepository pirataRepository;
    private final IslaRepository islaRepository;

    public PirataServiceImpl(PirataRepository pirataRepository, IslaRepository islaRepository) {
        this.pirataRepository = pirataRepository;
        this.islaRepository = islaRepository;
    }

    @Override
    public List<PirataDTO> buscarPiratas(Integer id, String nombre, String frutaDiablo, Boolean soloActivos) {
        String nombreLimpio = (nombre != null && !nombre.trim().isEmpty()) ? nombre.trim() : null;
        String frutaLimpia = (frutaDiablo != null && !frutaDiablo.trim().isEmpty()) ? frutaDiablo.trim() : null;
        return pirataRepository.buscarPiratasConFiltrosYTripulacion(id, nombreLimpio, frutaLimpia, soloActivos);
    }

    @Override
    public List<IslaEntity> listarIslas() {
        return islaRepository.findAll();
    }

    @Override
    public Integer insertarPirata(String nombre, String frutaDiablo, LocalDate fechaNacimiento,
                                 Integer idIsla, Boolean estaActivo) {

        IslaEntity isla = islaRepository.findById(idIsla).orElse(null);
        if (isla == null) return 0;

        PirataEntity p = new PirataEntity();
        p.setNombre(nombre);
        String fruta = (frutaDiablo != null && !frutaDiablo.trim().isEmpty()) ? frutaDiablo.trim() : null;
        p.setFrutaDelDiablo(fruta);
        p.setFechaNacimiento(fechaNacimiento);
        p.setEstaActivo(estaActivo != null ? estaActivo : Boolean.FALSE);
        p.setIsla(isla);

        return pirataRepository.save(p).getId();
    }

    @Override
    public Integer actualizarPirata(Integer id, String nombre, String frutaDiablo, LocalDate fechaNacimiento,
                                   Integer idIsla, Boolean estaActivo) {

        PirataEntity p = pirataRepository.findById(id).orElse(null);
        IslaEntity isla = islaRepository.findById(idIsla).orElse(null);
        if (p == null || isla == null) return 0;

        p.setNombre(nombre);
        String fruta = (frutaDiablo != null && !frutaDiablo.trim().isEmpty()) ? frutaDiablo.trim() : null;
        p.setFrutaDelDiablo(fruta);
        p.setFechaNacimiento(fechaNacimiento);
        p.setEstaActivo(estaActivo != null ? estaActivo : Boolean.FALSE);
        p.setIsla(isla);
        
        return pirataRepository.save(p).getId();
    }

    @Override
    public Integer borrarPirataLogico(Integer id) {
        PirataEntity p = pirataRepository.findById(id).orElse(null);
        if (p == null) return 0;
        p.setEstaActivo(false);
        return pirataRepository.save(p).getId();
    }

    @Override
    public List<PirataEntity> listarPiratasActivos() {
        return pirataRepository.listarPiratasActivos();
    }
}
