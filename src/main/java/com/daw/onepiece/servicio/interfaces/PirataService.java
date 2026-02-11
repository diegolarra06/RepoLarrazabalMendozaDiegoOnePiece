package com.daw.onepiece.servicio.interfaces;

import java.util.List;

import com.daw.onepiece.dtos.PirataDTO;
import com.daw.onepiece.entities.IslaEntity;
import com.daw.onepiece.entities.PirataEntity;

public interface PirataService {

    List<PirataDTO> buscarPiratas(Integer id, String nombre, String frutaDiablo, Boolean soloActivos);

    List<IslaEntity> listarIslas();

    Integer insertarPirata(String nombre, String frutaDiablo, java.time.LocalDate fechaNacimiento, Integer idIsla, Boolean estaActivo);

    Integer actualizarPirata(Integer id, String nombre, String frutaDiablo, java.time.LocalDate fechaNacimiento, Integer idIsla, Boolean estaActivo);
    
    Integer borrarPirataLogico(Integer id);

    List<PirataEntity> listarPiratasActivos();
}
