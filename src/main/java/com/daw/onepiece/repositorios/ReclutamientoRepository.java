package com.daw.onepiece.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.daw.onepiece.dtos.MiembroTripulacionDTO;
import com.daw.onepiece.entities.ReclutamientoEntity;

public interface ReclutamientoRepository extends JpaRepository<ReclutamientoEntity, Integer> {

	@Query("""
			    SELECT new com.daw.onepiece.dtos.MiembroTripulacionDTO(
			        p.id,
			        p.nombre,
			        r.rol,
			        p.frutaDelDiablo
			    )
			    FROM ReclutamientoEntity r
			    JOIN r.pirata p
			    WHERE r.tripulacion.id = :idTripulacion
			      AND r.esMiembroActual = true
			    ORDER BY p.id
			""")
	List<MiembroTripulacionDTO> listarMiembrosActuales(@Param("idTripulacion") Long idTripulacion);

	@Modifying
	@Transactional
	@Query("""
			    UPDATE ReclutamientoEntity r
			    SET r.esMiembroActual = false
			    WHERE r.pirata.id = :idPirata
			      AND r.esMiembroActual = true
			""")
	void desactivarReclutamientosDelPirata(@Param("idPirata") Integer idPirata);

	@Modifying
	@Transactional
	@Query("""
			    UPDATE ReclutamientoEntity r
			    SET r.esMiembroActual = false
			    WHERE r.pirata.id = :idPirata
			      AND r.tripulacion.id = :idTripulacion
			      AND r.esMiembroActual = true
			""")
	int eliminarMiembroActual(@Param("idPirata") Integer idPirata, @Param("idTripulacion") Long idTripulacion);

	@Query("""
			    SELECT t.nombre
			    FROM ReclutamientoEntity r
			    JOIN r.tripulacion t
			    WHERE r.pirata.id = :idPirata
			      AND r.esMiembroActual = true
			""")
	String obtenerNombreTripulacionActualDelPirata(@Param("idPirata") Integer idPirata);
}

/*DLM */