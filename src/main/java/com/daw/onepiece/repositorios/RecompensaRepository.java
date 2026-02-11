package com.daw.onepiece.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.daw.onepiece.dtos.RecompensaDTO;
import com.daw.onepiece.entities.RecompensaEntity;

public interface RecompensaRepository extends JpaRepository<RecompensaEntity, Integer> {

	@Query("""
			    SELECT new com.daw.onepiece.dtos.RecompensaDTO(
			        r.id,
			        p.id,
			        p.nombre,
			        t.nombre,
			        r.cantidad,
			        CASE WHEN r.estaVigente = true THEN 1 ELSE 0 END
			    )
			    FROM RecompensaEntity r
			    JOIN r.pirata p
			    LEFT JOIN p.reclutamientos rec ON rec.esMiembroActual = true
			    LEFT JOIN rec.tripulacion t
			    WHERE (:id IS NULL OR r.id = :id)
			      AND (:nombrePirata IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombrePirata, '%')))
			      AND (:idTripulacion IS NULL OR t.id = :idTripulacion)
			      AND (:cantidadMin IS NULL OR r.cantidad >= :cantidadMin)
			      AND (:soloVigentes IS NULL OR r.estaVigente = true)
			    ORDER BY r.id
			""")
	List<RecompensaDTO> buscarRecompensas(@Param("id") Integer id, @Param("nombrePirata") String nombrePirata,
			@Param("idTripulacion") Long idTripulacion, @Param("cantidadMin") java.math.BigDecimal cantidadMin,
			@Param("soloVigentes") Boolean soloVigentes);

	@Modifying
	@Transactional
	@Query("""
			    UPDATE RecompensaEntity r
			    SET r.estaVigente = false
			    WHERE r.pirata.id = :idPirata
			      AND r.estaVigente = true
			""")
	int desactivarRecompensaVigenteDelPirata(@Param("idPirata") Integer idPirata);
}

/*DLM */